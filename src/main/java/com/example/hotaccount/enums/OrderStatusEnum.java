package com.example.hotaccount.enums;


public enum OrderStatusEnum {

    LOCK(1, "已锁定"),

    CONFIRM(2, "已确认"),

    PAYED(3, "已付款"),

    shipped(4, "已发货"),
    SHIPPED(5, "确认收货"),
    IN_REFUND(6, "退款中"),
    REFUNDED(7, "退款完成"),


    ;


    private Integer key;

    private String desc;


    OrderStatusEnum(Integer key, String desc) {
        this.key = key;
        this.desc = desc;
    }


    public Integer getKey() {
        return key;
    }

    public String getDesc() {
        return desc;
    }
} 