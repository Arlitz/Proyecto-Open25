package com.open25.service.impl;

import com.open25.model.PurchaseOrder;
import com.open25.repository.PurchaseOrderRepository;
import com.open25.service.PurchaseOrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;

    public PurchaseOrderServiceImpl(PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    @Override
    public List<PurchaseOrder> findAll() {
        return purchaseOrderRepository.findAll();
    }

    @Override
    public PurchaseOrder findById(Long id) {
        return purchaseOrderRepository.findById(id).orElse(null);
    }

    @Override
    public PurchaseOrder save(PurchaseOrder purchaseOrder) {
        return purchaseOrderRepository.save(purchaseOrder);
    }

    @Override
    public PurchaseOrder update(Long id, PurchaseOrder purchaseOrder) {
        PurchaseOrder existingOrder = purchaseOrderRepository.findById(id).orElse(null);

        if (existingOrder == null) {
            return null;
        }

        existingOrder.setOrderNumber(purchaseOrder.getOrderNumber());
        existingOrder.setTotalAmount(purchaseOrder.getTotalAmount());
        existingOrder.setStatus(purchaseOrder.getStatus());
        existingOrder.setOrderDate(purchaseOrder.getOrderDate());
        existingOrder.setCustomer(purchaseOrder.getCustomer());

        return purchaseOrderRepository.save(existingOrder);
    }

    @Override
    public void deleteById(Long id) {
        purchaseOrderRepository.deleteById(id);
    }
}