package com.example.hotaccount.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.example.hotaccount.dao.HistoricalHotAccountMapper;
import com.example.hotaccount.enums.DataSourceEnum;
import com.example.hotaccount.entity.HistoricalHotMerchantAccount;
import com.example.hotaccount.model.HotAccountBO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author huahai
 */
@Service
public class MysqlHistoricalHandleServiceImpl extends HistoricalHandleServiceImpl {

    @Autowired
    private HistoricalHotAccountMapper mapper;

    @Override
    public DataSourceEnum dataSource() {
        return DataSourceEnum.MYSQL_HOT_ACCOUNT_HISTORICAL;
    }

    @Override
    public boolean save(HotAccountBO hotAccountBO) {
        HistoricalHotMerchantAccount historicalHotMerchantAccount = new HistoricalHotMerchantAccount();
        BeanUtil.copyProperties(hotAccountBO, historicalHotMerchantAccount);

        historicalHotMerchantAccount.setId(UUID.randomUUID().toString());
        // 这里写入历史表需要分表
        mapper.addHistoricalHotMerchantAccount(historicalHotMerchantAccount);
        return true;
    }

    @Override
    public boolean update(HotAccountBO hotAccountBO) {
        return false;
    }
} 