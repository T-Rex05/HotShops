package com.example.hotaccount.service.impl;

import java.sql.Wrapper;
import java.util.*;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.hotaccount.bean.Order;
import com.example.hotaccount.dao.OrderMapper;
import com.example.hotaccount.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    public List<Order> getAllWithPagination(int current, int size) {
        Page<Order> page = new Page<>(current, size);
        IPage<Order> orderList = orderMapper.selectPage(page, null);
        return orderList.getRecords();
    }

    @Override
    public Order queryOrderById(String orderId) {
        return orderMapper.selectById(orderId);
    }

    @Override
    public int updateOrderByStatus(Order order) {
        LambdaUpdateWrapper<Order> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(Order::getMoney, order.getMoney());
        wrapper.set(Order::getStatus, order.getStatus());
        wrapper.set(Order::getModifyTime, order.getModifyTime());
        wrapper.eq(Order::getOrderId, order.getOrderId());
        //乐观锁更新
        wrapper.ge(Order::getStatus, order.getStatus());

        return orderMapper.update(order, wrapper);
    }
} 