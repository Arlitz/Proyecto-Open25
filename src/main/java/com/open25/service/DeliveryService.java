package com.open25.service;

import com.open25.model.Delivery;
import java.util.List;

public interface DeliveryService {

    List<Delivery> findAll();

    Delivery findById(Long id);

    Delivery save(Delivery delivery);

    Delivery update(Long id, Delivery delivery);

    void deleteById(Long id);
}