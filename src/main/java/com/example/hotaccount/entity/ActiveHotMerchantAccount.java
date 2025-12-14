package com.example.hotaccount.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 10张表 热点账户记录表
 * 不能用merchantId 分表， 会导致数量不均匀
 * 所以要是用id 分表 ，但是这样有个缺点，就是不能根据merchantId查询， 因为不知道在哪张表里，所以需要同步到ES中，通过ES查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("active_hot_merchant_accounts_*")
public class ActiveHotMerchantAccount {

    private String id;
    /**
     * 唯一健 也是分区健
     */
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