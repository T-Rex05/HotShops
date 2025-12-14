package com.example.hotaccount.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.hotaccount.bean.Order;
import com.example.hotaccount.entity.ActiveHotMerchantAccount;

import java.util.List;

public interface HotAccountService extends IService<ActiveHotMerchantAccount> {

   void insert(ActiveHotMerchantAccount account);
   void updateRefreshTime(ActiveHotMerchantAccount account);
   ActiveHotMerchantAccount queryByUniqueKey(ActiveHotMerchantAccount account);

} 