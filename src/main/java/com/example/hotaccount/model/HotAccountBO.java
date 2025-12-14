package com.example.hotaccount.model;

import lombok.Data;

/**
 * @author huahai
 */
@Data
public class HotAccountBO {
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