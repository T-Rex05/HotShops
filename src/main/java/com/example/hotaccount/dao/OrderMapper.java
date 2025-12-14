package com.example.hotaccount.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.hotaccount.bean.Order;

import java.util.List;

public interface OrderMapper extends BaseMapper<Order> {

    List<Order> selectAllWithPagination(Page<Order> page);
} 