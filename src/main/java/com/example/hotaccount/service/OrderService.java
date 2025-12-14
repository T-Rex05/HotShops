package com.example.hotaccount.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.hotaccount.bean.Order;

import java.util.*;
public interface OrderService extends IService<Order> {

   List<Order> getAllWithPagination(int current, int size);
   Order queryOrderById(String orderId);
   int updateOrderByStatus(Order order);
} 