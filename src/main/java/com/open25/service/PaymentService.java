package com.open25.service;

import com.open25.model.Payment;
import java.util.List;

public interface PaymentService {

    List<Payment> findAll();

    Payment findById(Long id);

    Payment save(Payment payment);

    Payment update(Long id, Payment payment);

    void deleteById(Long id);
}