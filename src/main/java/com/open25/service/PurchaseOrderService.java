package com.open25.service;

import com.open25.model.PurchaseOrder;
import java.util.List;

public interface PurchaseOrderService {

    List<PurchaseOrder> findAll();

    PurchaseOrder findById(Long id);

    PurchaseOrder save(PurchaseOrder purchaseOrder);

    PurchaseOrder update(Long id, PurchaseOrder purchaseOrder);

    void deleteById(Long id);
}