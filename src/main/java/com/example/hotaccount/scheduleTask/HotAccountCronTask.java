package com.example.hotaccount.scheduleTask;


import com.example.hotaccount.bean.Order;
import com.example.hotaccount.entity.ActiveHotMerchantAccount;
import com.example.hotaccount.service.HotAccountService;
import com.example.hotaccount.service.OrderService;
import com.example.hotaccount.service.impl.MQServiceImpl;
import com.example.hotaccount.untils.RedisUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.example.hotaccount.untils.RedisConstantPreffix.allTraffic;
import static org.apache.commons.lang3.RandomStringUtils.random;


@Service
public class HotAccountCronTask {

    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private HotAccountService hotAccountService;


    @Autowired
    private MQServiceImpl mqServiceImpl;

    private static final double rate = 0.005d;
    private final int hotAccountValue = 1000;

    //每隔10分钟 统计热点账户
    @Scheduled(fixedRate = 1000 * 60 * 10)
    public void statisticsHotAccount() {
        String lockKey = "hotAccountRedisLock";

        // 获取当前时间戳，精确到分钟
        try {
            //集群环境中只能有一台机器抢到锁执行 统计
            boolean b = tryAcquireLock(lockKey);
            if (!b) {
                return;
            }
            double allTrafficLast6Hours = getAvgTrafficLast6Hours();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmm");
            Map map = new HashMap<String, Integer>();
            //统计过去15分钟的订单数
            long time = System.currentTimeMillis();
            for (int i = 0; i < 15; i++) {
                String minuteKey = sdf.format(new Date(time - i * 60 * 1000));
                Map<Object, Object> itemMap = redisUtil.hmget(minuteKey);
                for (Map.Entry<Object, Object> entry : itemMap.entrySet()) {
                    String accountID = (String) entry.getKey();
                    int value = (Integer) entry.getValue();
                    map.put(accountID, (int) map.getOrDefault(accountID, 0) + value);
                }

            }

            for (Object key : map.keySet()) {
                Integer num = (Integer) map.get(key);
                if (num > allTrafficLast6Hours) {
                    //记录热点账户
                    ActiveHotMerchantAccount activeHotMerchantAccount = new ActiveHotMerchantAccount();
                    activeHotMerchantAccount.setMerchantId((String) key);
                    activeHotMerchantAccount.setCategory("商家类型");
                    activeHotMerchantAccount.setId((String) key);
                    activeHotMerchantAccount.setCreatedAt(time);
                    activeHotMerchantAccount.setUpdatedAt(time);
                    // rpc 获取 risk score
                    activeHotMerchantAccount.setTotalTransactions(num);
                    activeHotMerchantAccount.setInterval(1000 * 60 * 15);
                    activeHotMerchantAccount.setRefreshTime(time);
                    ActiveHotMerchantAccount byId = hotAccountService.queryByUniqueKey(activeHotMerchantAccount);
                    if (byId != null) {
                        hotAccountService.updateRefreshTime(activeHotMerchantAccount);
                    } else {
                        hotAccountService.insert(activeHotMerchantAccount);
                    }
                }
            }
        } finally {
            releaseLock(lockKey);
        }

    }


    public double getAvgTrafficLast6Hours() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHH");
        long time = System.currentTimeMillis();

        long sum = 0l;
        for (int i = 0; i < 6; i++) {

            String hourKey = sdf.format(new Date(time - i * 60 * 60 * 1000));
            long o = (long) redisUtil.get(allTraffic + hourKey);

            sum += o;

        }
        //15mins' threshold
        return (sum / (6 * 4)) * rate;
    }

    //尝试获取分布式锁
    public boolean tryAcquireLock(String lockKey) {
        return redisUtil.set(lockKey, 1, 10, TimeUnit.SECONDS);
    }

    public void releaseLock(String lockKey) {
        redisUtil.del(lockKey);
    }


} 