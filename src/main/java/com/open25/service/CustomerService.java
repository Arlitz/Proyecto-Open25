package com.open25.service;

import com.open25.model.Customer;
import java.util.List;

public interface CustomerService {

    List<Customer> findAll();

    Customer findById(Long id);

    Customer save(Customer customer);

    Customer update(Long id, Customer customer);

    void deleteById(Long id);
}