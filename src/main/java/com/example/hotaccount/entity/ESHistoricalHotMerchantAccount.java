package com.example.hotaccount.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 热点账户记录ES表  和 historical_hot_merchant_accounts_* 一一对应
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ESHistoricalHotMerchantAccount {

    private String id;
    private String merchantId;
    private String merchantName;
    private String category;
    private int totalTransactions;
    private int interval;
    private long refreshTime;
    private int riskScore;
    /**
     * partition key
     */
    private long createdAt;
    private long updatedAt;

    public String indexName(){
        return "historical_hot_merchant_accounts_index";
    }
} 