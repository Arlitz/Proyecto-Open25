package com.open25.service.impl;

import com.open25.model.Delivery;
import com.open25.repository.DeliveryRepository;
import com.open25.service.DeliveryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryServiceImpl(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    @Override
    public List<Delivery> findAll() {
        return deliveryRepository.findAll();
    }

    @Override
    public Delivery findById(Long id) {
        return deliveryRepository.findById(id).orElse(null);
    }

    @Override
    public Delivery save(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }

    @Override
    public Delivery update(Long id, Delivery delivery) {
        Delivery existingDelivery = deliveryRepository.findById(id).orElse(null);

        if (existingDelivery == null) {
            return null;
        }

        existingDelivery.setRecipientName(delivery.getRecipientName());
        existingDelivery.setPhone(delivery.getPhone());
        existingDelivery.setAddress(delivery.getAddress());
        existingDelivery.setDistrict(delivery.getDistrict());
        existingDelivery.setProvince(delivery.getProvince());
        existingDelivery.setDepartment(delivery.getDepartment());
        existingDelivery.setDeliveryStatus(delivery.getDeliveryStatus());
        existingDelivery.setEstimatedDate(delivery.getEstimatedDate());
        existingDelivery.setPurchaseOrder(delivery.getPurchaseOrder());

        return deliveryRepository.save(existingDelivery);
    }

    @Override
    public void deleteById(Long id) {
        deliveryRepository.deleteById(id);
    }
}