package com.example.hotaccount.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.hotaccount.bean.Order;
import com.example.hotaccount.dao.OrderMapper;
import com.example.hotaccount.dao.RealtimeHotAccountMapper;
import com.example.hotaccount.entity.ActiveHotMerchantAccount;
import com.example.hotaccount.service.HotAccountService;
import com.example.hotaccount.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RealtimeHotAccountServiceImpl extends ServiceImpl<RealtimeHotAccountMapper, ActiveHotMerchantAccount> implements HotAccountService {

    @Autowired
    private RealtimeHotAccountMapper realtimeHotAccountMapper;

    @Override
    public void insert(ActiveHotMerchantAccount account) {
        realtimeHotAccountMapper.insert(account);
    }

    @Override
    public void updateRefreshTime(ActiveHotMerchantAccount account) {
        LambdaUpdateWrapper<ActiveHotMerchantAccount> wrapper = new LambdaUpdateWrapper<>();
        wrapper.set(ActiveHotMerchantAccount::getRefreshTime, account.getRefreshTime());
        wrapper.set(ActiveHotMerchantAccount::getInterval, account.getInterval());
        wrapper.set(ActiveHotMerchantAccount::getTotalTransactions, account.getTotalTransactions());
        wrapper.set(ActiveHotMerchantAccount::getRefreshTime, account.getRefreshTime());

        wrapper.eq(ActiveHotMerchantAccount::getMerchantId, account.getMerchantId());
        wrapper.ge(ActiveHotMerchantAccount::getUpdatedAt, account.getUpdatedAt());
        wrapper.ge(ActiveHotMerchantAccount::getRefreshTime, account.getRefreshTime());

        realtimeHotAccountMapper.update(account, wrapper);
    }

    @Override
    public ActiveHotMerchantAccount queryByUniqueKey(ActiveHotMerchantAccount account) {
        LambdaQueryWrapper<ActiveHotMerchantAccount> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ActiveHotMerchantAccount::getMerchantId, account.getMerchantId());

        return realtimeHotAccountMapper.selectOne(wrapper);
    }
} 