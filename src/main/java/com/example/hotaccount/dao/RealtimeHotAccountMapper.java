package com.example.hotaccount.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.hotaccount.entity.ActiveHotMerchantAccount;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface RealtimeHotAccountMapper extends BaseMapper<ActiveHotMerchantAccount> {

    @Update("UPDATE active_hot_merchant_accounts SET merchant_id = #{merchantId}, merchant_name = #{merchantName}, category = #{category}, total_transactions = #{totalTransactions}, interval = #{interval}, last_active = #{lastActive}, risk_score = #{riskScore} WHERE id = #{id}")
    void updateActiveHotMerchantAccount(ActiveHotMerchantAccount account);
} 