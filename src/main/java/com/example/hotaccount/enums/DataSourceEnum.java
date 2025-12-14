package com.example.hotaccount.enums;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

/**
 * @author huahai
 */

@Getter
@AllArgsConstructor
public enum DataSourceEnum {

    MYSQL_HOT_ACCOUNT_HISTORICAL,
    REDIS_HOT_ACCOUNT,
    ES_HOT_ACCOUNT_HISTORICAL;

} 