package com.open25.service.impl;

import com.open25.model.OrderDetail;
import com.open25.repository.OrderDetailRepository;
import com.open25.service.OrderDetailService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderDetailServiceImpl implements OrderDetailService {

    private final OrderDetailRepository orderDetailRepository;

    public OrderDetailServiceImpl(OrderDetailRepository orderDetailRepository) {
        this.orderDetailRepository = orderDetailRepository;
    }

    @Override
    public List<OrderDetail> findAll() {
        return orderDetailRepository.findAll();
    }

    @Override
    public OrderDetail findById(Long id) {
        return orderDetailRepository.findById(id).orElse(null);
    }

    @Override
    public OrderDetail save(OrderDetail orderDetail) {
        return orderDetailRepository.save(orderDetail);
    }

    @Override
    public OrderDetail update(Long id, OrderDetail orderDetail) {
        OrderDetail existingDetail = orderDetailRepository.findById(id).orElse(null);

        if (existingDetail == null) {
            return null;
        }

        existingDetail.setQuantity(orderDetail.getQuantity());
        existingDetail.setUnitPrice(orderDetail.getUnitPrice());
        existingDetail.setSubtotal(orderDetail.getSubtotal());
        existingDetail.setPurchaseOrder(orderDetail.getPurchaseOrder());
        existingDetail.setProduct(orderDetail.getProduct());

        return orderDetailRepository.save(existingDetail);
    }

    @Override
    public void deleteById(Long id) {
        orderDetailRepository.deleteById(id);
    }
}