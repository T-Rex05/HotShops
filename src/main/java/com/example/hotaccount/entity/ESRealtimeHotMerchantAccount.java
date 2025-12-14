package com.example.hotaccount.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 热点账户实时ES表 和 mysql active_hot_merchant_accounts_* 一一对应
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ESRealtimeHotMerchantAccount {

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

    public String indexName(){
        return "realtime_hot_merchant_accounts_index";
    }
} 