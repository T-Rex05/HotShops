package com.example.hotaccount.consumer;


import com.example.hotaccount.bean.Order;
import com.example.hotaccount.enums.OrderStatusEnum;
import com.example.hotaccount.service.impl.MQServiceImpl;
import com.example.hotaccount.service.OrderService;
import com.example.hotaccount.untils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

import static com.example.hotaccount.untils.RedisConstantPreffix.allTraffic;

@Slf4j
@Component
@RocketMQMessageListener(topic = "order", consumerGroup = "order-consumer-group")
public class OrderConsumer implements RocketMQListener<Order> {

    @Autowired
    RedisUtil redisUtil;

    @Autowired
    MQServiceImpl mqServiceImpl;

    @Autowired
    OrderService orderService;

    private static final long DDL_DAY = 1000 *60 * 60 * 24;
    private static final long DDL_HOUR = 1000 * 60 * 60 * 2;


    /**
     * 入口
     * @param order
     */
    @Override
    public void onMessage(Order order) {
        if (order == null) {
            return;
        }

        // 1. 先落库
        Order orderExisted = orderService.queryOrderById(order.getOrderId());
        if (orderExisted != null && orderExisted.getStatus() == order.getStatus()) {
            //重复消息 不需要处理
            return;
        }
        if (orderExisted != null && orderExisted.getStatus() < order.getStatus()) {
            orderService.updateOrderByStatus(order);
        }
        if (orderExisted == null) {
            orderService.save(order);
        }


        // other business

        handleHotAccount(order);
    }



    @Async
    public void handleHotAccount(Order order) {
        // 判断订单的状态是否是已付款
        if (order.getStatus() != OrderStatusEnum.PAYED.getKey()) {
            return;
        }
        SimpleDateFormat sdfDay = new SimpleDateFormat("yyyyMMddHH");
        String currentTimeDay = sdfDay.format(new Date());

        //流量统计 按小时
        if (currentTimeDay != null) {
            redisUtil.incr(allTraffic + currentTimeDay, 1);
        } else {
            //看看是不是原子 //  todo： 过期时间应该用nacos 配置
            redisUtil.set(allTraffic + currentTimeDay,  DDL_DAY);
            redisUtil.incr(allTraffic + currentTimeDay, 1);

        }



        //滑动窗口 统计
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmm");
        String currentTime = sdf.format(new Date());
        //统计订单信息 + 1
        //先判断key存不存在
        String value = (String) redisUtil.hget(currentTime, "hot_account_id:" + order.getMerchantId());
        if (value != null) {
            redisUtil.hincr(currentTime, "hot_account_id:" + order.getMerchantId(), 1);
        } else {
            //看看是不是原子 //  todo： 过期时间应该用nacos 配置
            redisUtil.hset(currentTime, order.getMerchantId(), 1, DDL_HOUR);
        }
    }
} 