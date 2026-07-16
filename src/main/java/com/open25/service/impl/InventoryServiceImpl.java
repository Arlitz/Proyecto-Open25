package com.open25.service.impl;

import com.open25.model.Inventory;
import com.open25.repository.InventoryRepository;
import com.open25.service.InventoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public List<Inventory> findAll() {
        return inventoryRepository.findAll();
    }

    @Override
    public Inventory findById(Long id) {
        return inventoryRepository.findById(id).orElse(null);
    }

    @Override
    public Inventory save(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    @Override
    public Inventory update(Long id, Inventory inventory) {
        Inventory existingInventory = inventoryRepository.findById(id).orElse(null);

        if (existingInventory == null) {
            return null;
        }

        existingInventory.setCurrentStock(inventory.getCurrentStock());
        existingInventory.setMinimumStock(inventory.getMinimumStock());
        existingInventory.setMaximumStock(inventory.getMaximumStock());
        existingInventory.setStockStatus(inventory.getStockStatus());
        existingInventory.setProduct(inventory.getProduct());

        return inventoryRepository.save(existingInventory);
    }

    @Override
    public void deleteById(Long id) {
        inventoryRepository.deleteById(id);
    }
}