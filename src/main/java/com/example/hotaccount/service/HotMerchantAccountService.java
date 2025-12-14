package com.example.hotaccount.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.hotaccount.entity.HotMerchantAccount;

/**
 * 热点商户账户服务接口
 *
 * @author huahai
 */
public interface HotMerchantAccountService extends IService<HotMerchantAccount> {

    /**
     * 插入热点商户账户
     *
     * @param account 热点商户账户
     */
    void insert(HotMerchantAccount account);

    /**
     * 更新热点商户账户刷新时间
     *
     * @param account 热点商户账户
     */
    void updateRefreshTime(HotMerchantAccount account);

    /**
     * 根据唯一键查询热点商户账户
     *
     * @param account 热点商户账户
     * @return 热点商户账户
     */
    HotMerchantAccount queryByUniqueKey(HotMerchantAccount account);
} 