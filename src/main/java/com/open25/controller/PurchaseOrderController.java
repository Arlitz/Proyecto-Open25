package com.open25.controller;

import com.open25.model.PurchaseOrder;
import com.open25.service.PurchaseOrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    @GetMapping
    public List<PurchaseOrder> findAll() {
        return purchaseOrderService.findAll();
    }

    @GetMapping("/{id}")
    public PurchaseOrder findById(@PathVariable Long id) {
        return purchaseOrderService.findById(id);
    }

    @PostMapping
    public PurchaseOrder save(@RequestBody PurchaseOrder purchaseOrder) {
        return purchaseOrderService.save(purchaseOrder);
    }

    @PutMapping("/{id}")
    public PurchaseOrder update(@PathVariable Long id, @RequestBody PurchaseOrder purchaseOrder) {
        return purchaseOrderService.update(id, purchaseOrder);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        purchaseOrderService.deleteById(id);
    }
}