package com.open25.service;

import com.open25.model.OrderDetail;
import java.util.List;

public interface OrderDetailService {

    List<OrderDetail> findAll();

    OrderDetail findById(Long id);

    OrderDetail save(OrderDetail orderDetail);

    OrderDetail update(Long id, OrderDetail orderDetail);

    void deleteById(Long id);
}