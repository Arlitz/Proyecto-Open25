package com.open25.repository;

import com.open25.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository
        extends JpaRepository<Delivery, Long> {
}
