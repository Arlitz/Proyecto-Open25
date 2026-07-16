package com.open25.service.impl;

import com.open25.model.Payment;
import com.open25.repository.PaymentRepository;
import com.open25.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public List<Payment> findAll() {
        return paymentRepository.findAll();
    }

    @Override
    public Payment findById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }

    @Override
    public Payment save(Payment payment) {
        return paymentRepository.save(payment);
    }

    @Override
    public Payment update(Long id, Payment payment) {
        Payment existingPayment = paymentRepository.findById(id).orElse(null);

        if (existingPayment == null) {
            return null;
        }

        existingPayment.setPaymentMethod(payment.getPaymentMethod());
        existingPayment.setAmount(payment.getAmount());
        existingPayment.setStatus(payment.getStatus());
        existingPayment.setPaymentDate(payment.getPaymentDate());
        existingPayment.setPurchaseOrder(payment.getPurchaseOrder());

        return paymentRepository.save(existingPayment);
    }

    @Override
    public void deleteById(Long id) {
        paymentRepository.deleteById(id);
    }
}