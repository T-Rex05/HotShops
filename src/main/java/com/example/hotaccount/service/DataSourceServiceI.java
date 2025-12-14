package com.example.hotaccount.service;

import com.example.hotaccount.enums.DataSourceEnum;
import com.example.hotaccount.model.HotAccountBO;

/**
 * @author huahai
 */
public interface DataSourceServiceI {
    DataSourceEnum dataSource();

    boolean save(HotAccountBO hotAccountBO);
    boolean update(HotAccountBO hotAccountBO);
} 