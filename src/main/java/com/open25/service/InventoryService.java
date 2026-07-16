package com.open25.service;

import com.open25.model.Inventory;
import java.util.List;

public interface InventoryService {

    List<Inventory> findAll();

    Inventory findById(Long id);

    Inventory save(Inventory inventory);

    Inventory update(Long id, Inventory inventory);

    void deleteById(Long id);
}