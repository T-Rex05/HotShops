package com.example.hotaccount.task;

import com.example.hotaccount.constant.RedisConstants;
import com.example.hotaccount.entity.HotMerchantAccount;
import com.example.hotaccount.service.HotMerchantAccountService;
import com.example.hotaccount.util.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 热点商户账户定时任务
 *
 * @author huahai
 */
@Slf4j
@Component
public class HotMerchantAccountTask {

    /**
     * 热点账户阈值比例
     */
    private static final double HOT_ACCOUNT_RATE = 0.005d;

    /**
     * 热点账户值
     */
    private static final int HOT_ACCOUNT_VALUE = 1000;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private HotMerchantAccountService hotMerchantAccountService;

    /**
     * 统计热点账户
     * 每10分钟执行一次
     */
    @Scheduled(fixedRate = 1000 * 60 * 10)
    public void statisticsHotAccount() {
        String lockKey = RedisConstants.HOT_ACCOUNT_LOCK;
        try {
            // 集群环境中只能有一台机器抢到锁执行统计
            if (!tryAcquireLock(lockKey)) {
                return;
            }

            double avgTrafficLast6Hours = getAvgTrafficLast6Hours();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmm");
            Map<String, Integer> merchantTrafficMap = new HashMap<>(16);

            // 统计过去15分钟的订单数
            long currentTime = System.currentTimeMillis();
            for (int i = 0; i < 15; i++) {
                String minuteKey = sdf.format(new Date(currentTime - i * 60 * 1000));
                Map<Object, Object> itemMap = redisUtil.hmget(minuteKey);
                for (Map.Entry<Object, Object> entry : itemMap.entrySet()) {
                    String merchantId = (String) entry.getKey();
                    int value = (Integer) entry.getValue();
                    merchantTrafficMap.merge(merchantId, value, Integer::sum);
                }
            }

            // 处理热点账户
            for (Map.Entry<String, Integer> entry : merchantTrafficMap.entrySet()) {
                String merchantId = entry.getKey();
                Integer traffic = entry.getValue();
                if (traffic > avgTrafficLast6Hours) {
                    processHotMerchantAccount(merchantId, traffic, currentTime);
                }
            }
        } catch (Exception e) {
            log.error("Statistics hot account failed", e);
        } finally {
            releaseLock(lockKey);
        }
    }

    /**
     * 获取过去6小时的平均流量
     *
     * @return 平均流量
     */
    private double getAvgTrafficLast6Hours() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHH");
        long currentTime = System.currentTimeMillis();
        long sum = 0L;

        for (int i = 0; i < 6; i++) {
            String hourKey = sdf.format(new Date(currentTime - i * 60 * 60 * 1000));
            Long traffic = (Long) redisUtil.get(RedisConstants.TRAFFIC_PREFIX + hourKey);
            if (traffic != null) {
                sum += traffic;
            }
        }

        // 15分钟阈值
        return (sum / (6.0 * 4)) * HOT_ACCOUNT_RATE;
    }

    /**
     * 处理热点商户账户
     *
     * @param merchantId 商户ID
     * @param traffic 流量
     * @param currentTime 当前时间
     */
    private void processHotMerchantAccount(String merchantId, Integer traffic, long currentTime) {
        HotMerchantAccount account = new HotMerchantAccount();
        account.setMerchantId(merchantId);
        account.setCategory("商家类型");
        account.setId(merchantId);
        account.setCreatedAt(currentTime);
        account.setUpdatedAt(currentTime);
        account.setTotalTransactions(traffic);
        account.setInterval(1000 * 60 * 15);
        account.setRefreshTime(currentTime);

        HotMerchantAccount existingAccount = hotMerchantAccountService.queryByUniqueKey(account);
        if (existingAccount != null) {
            hotMerchantAccountService.updateRefreshTime(account);
        } else {
            hotMerchantAccountService.insert(account);
        }
    }

    /**
     * 尝试获取分布式锁
     *
     * @param lockKey 锁的key
     * @return 是否获取成功
     */
    private boolean tryAcquireLock(String lockKey) {
        return redisUtil.set(lockKey, 1, RedisConstants.LOCK_TIMEOUT_SECONDS, TimeUnit.SECONDS);
    }

    /**
     * 释放分布式锁
     *
     * @param lockKey 锁的key
     */
    private void releaseLock(String lockKey) {
        redisUtil.del(lockKey);
    }
} 