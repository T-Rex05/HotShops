package com.example.hotaccount.consumer;

import cn.hutool.core.bean.BeanUtil;
import com.example.hotaccount.entity.ActiveHotMerchantAccount;
import com.example.hotaccount.model.HotAccountBO;
import com.example.hotaccount.service.DataSourceServiceI;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import top.javatool.canal.client.annotation.CanalTable;
import top.javatool.canal.client.handler.EntryHandler;

import java.util.List;


@Component
@CanalTable("active_hot_merchant_accounts")
public class HotAccountBinlogHander implements EntryHandler<ActiveHotMerchantAccount> {


    @Resource
    List<DataSourceServiceI> dataSourceServices;

    @Override
    public void insert(ActiveHotMerchantAccount account) {
        HotAccountBO hotAccountBO = new HotAccountBO();

        BeanUtil.copyProperties(account, hotAccountBO);
        /**
         * 伪责任链模式，面试的时候可以说
         */
        dataSourceServices.stream().allMatch(x -> x.save(hotAccountBO));

    }

    @Override
    public void update(ActiveHotMerchantAccount before, ActiveHotMerchantAccount after) {
        HotAccountBO hotAccountBO = new HotAccountBO();

        BeanUtil.copyProperties(after, hotAccountBO);
        /**
         * 责任链模式，面试的时候可以说
         */
        dataSourceServices.stream().allMatch(x -> x.update(hotAccountBO));
    }

} 