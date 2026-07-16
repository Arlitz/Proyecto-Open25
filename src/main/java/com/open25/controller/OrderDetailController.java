package com.open25.controller;

import com.open25.model.OrderDetail;
import com.open25.service.OrderDetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-details")
public class OrderDetailController {

    private final OrderDetailService orderDetailService;

    public OrderDetailController(OrderDetailService orderDetailService) {
        this.orderDetailService = orderDetailService;
    }

    @GetMapping
    public List<OrderDetail> findAll() {
        return orderDetailService.findAll();
    }

    @GetMapping("/{id}")
    public OrderDetail findById(@PathVariable Long id) {
        return orderDetailService.findById(id);
    }

    @PostMapping
    public OrderDetail save(@RequestBody OrderDetail orderDetail) {
        return orderDetailService.save(orderDetail);
    }

    @PutMapping("/{id}")
    public OrderDetail update(@PathVariable Long id, @RequestBody OrderDetail orderDetail) {
        return orderDetailService.update(id, orderDetail);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        orderDetailService.deleteById(id);
    }
}