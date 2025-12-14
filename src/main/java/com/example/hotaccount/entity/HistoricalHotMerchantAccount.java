package com.example.hotaccount.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分表100 热点账户记录表
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("historical_hot_merchant_accounts_*")
public class HistoricalHotMerchantAccount {

    /**
     * 分区健  随机生成没有业务含义
     */
    private String id;
    private String merchantId;
    private String merchantName;
    private String category;
    private int totalTransactions;
    private int interval;
    private long refreshTime;
    private int riskScore;
    private long createdAt;
    private long updatedAt;
} 