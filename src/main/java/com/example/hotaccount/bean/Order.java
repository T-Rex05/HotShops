package com.example.hotaccount.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private String orderId;

    private Double money;

    private Integer status;


    private String merchantId;

    private String userId;

    private Date createTime;

    private Date modifyTime;

} 