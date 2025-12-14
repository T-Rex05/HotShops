package com.example.hotaccount.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.hotaccount.entity.HistoricalHotMerchantAccount;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface HistoricalHotAccountMapper extends BaseMapper<HistoricalHotMerchantAccount> {
    @Insert("INSERT INTO historical_hot_merchant_accounts (merchant_id, merchant_name, category, total_transactions, interval, active_period_start, active_period_end, risk_score) VALUES (#{merchantId}, #{merchantName}, #{category}, #{totalTransactions}, #{interval}, #{activePeriodStart}, #{activePeriodEnd}, #{riskScore})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void addHistoricalHotMerchantAccount(HistoricalHotMerchantAccount account);

    @Update("UPDATE historical_hot_merchant_accounts SET merchant_id = #{merchantId}, merchant_name = #{merchantName}, category = #{category}, total_transactions = #{totalTransactions}, interval = #{interval}, active_period_start = #{activePeriodStart}, active_period_end = #{activePeriodEnd}, risk_score = #{riskScore} WHERE id = #{id}")
    void updateHistoricalHotMerchantAccount(HistoricalHotMerchantAccount account);

    @Delete("DELETE FROM historical_hot_merchant_accounts WHERE id = #{id}")
    void deleteHistoricalHotMerchantAccount(int id);

    @Select("SELECT * FROM historical_hot_merchant_accounts WHERE id = #{id}")
    HistoricalHotMerchantAccount getHistoricalHotMerchantAccountById(int id);

    @Select("SELECT * FROM historical_hot_merchant_accounts")
    List<HistoricalHotMerchantAccount> getAllHistoricalHotMerchantAccounts();
} 