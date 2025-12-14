package com.example.hotaccount.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.hotaccount.dao.HotMerchantAccountMapper;
import com.example.hotaccount.entity.HotMerchantAccount;
import com.example.hotaccount.service.HotMerchantAccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 热点商户账户服务实现类
 *
 * @author huahai
 */
@Slf4j
@Service
public class HotMerchantAccountServiceImpl extends ServiceImpl<HotMerchantAccountMapper, HotMerchantAccount>
        implements HotMerchantAccountService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insert(HotMerchantAccount account) {
        try {
            save(account);
            log.info("Insert hot merchant account success, merchantId: {}", account.getMerchantId());
        } catch (Exception e) {
            log.error("Insert hot merchant account failed, merchantId: {}", account.getMerchantId(), e);
            throw e;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRefreshTime(HotMerchantAccount account) {
        try {
            updateById(account);
            log.info("Update hot merchant account refresh time success, merchantId: {}", account.getMerchantId());
        } catch (Exception e) {
            log.error("Update hot merchant account refresh time failed, merchantId: {}", account.getMerchantId(), e);
            throw e;
        }
    }

    @Override
    public HotMerchantAccount queryByUniqueKey(HotMerchantAccount account) {
        try {
            return lambdaQuery()
                    .eq(HotMerchantAccount::getMerchantId, account.getMerchantId())
                    .one();
        } catch (Exception e) {
            log.error("Query hot merchant account failed, merchantId: {}", account.getMerchantId(), e);
            throw e;
        }
    }
} 