package org.example.ecominventoryservice.service;

import org.example.ecominventoryservice.model.Inventory;
import org.example.ecominventoryservice.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Entity;

import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    InventoryRepository inventoryRepository;

    public Inventory checkStock(Long productId){
        Optional<Inventory> inv = inventoryRepository.findById(productId);
        return inv.get();
    }

    public String addProduct(Inventory inventory) {
        inventoryRepository.save(inventory);
        return "Product added ";
    }

    public String updateProduct(Inventory inventory) {
        inventoryRepository.save(inventory);
        return "Product updated";
    }
}