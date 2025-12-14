package com.example.hotaccount.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 热点商户账户实体类
 *
 * @author huahai
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@TableName("active_hot_merchant_accounts_*")
public class HotMerchantAccount {

    /**
     * 主键ID
     */
    private String id;

    /**
     * 商户ID（唯一键，分区键）
     */
    private String merchantId;

    /**
     * 商户名称
     */
    private String merchantName;

    /**
     * 商户类别
     */
    private String category;

    /**
     * 总交易数
     */
    private Integer totalTransactions;

    /**
     * 时间间隔（毫秒）
     */
    private Integer interval;

    /**
     * 刷新时间
     */
    private Long refreshTime;

    /**
     * 风险评分
     */
    private Integer riskScore;

    /**
     * 创建时间
     */
    private Long createdAt;

    /**
     * 更新时间
     */
    private Long updatedAt;
} 