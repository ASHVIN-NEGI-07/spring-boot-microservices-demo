package org.example.ecominventoryservice.controller;

import org.example.ecominventoryservice.model.Inventory;
import org.example.ecominventoryservice.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public Inventory checkInventory(@PathVariable("productId") Long productId) throws Exception {
        Thread.sleep(10000);
     //   throw new Exception("Inventory service is down");
      //  System.out.println("Checking inventory for productId: " + productId);
        return inventoryService.checkStock(productId);
    }

    @PostMapping
    public String addProduct(@RequestBody Inventory inventory){
        return inventoryService.addProduct(inventory);
    }

    @PutMapping
    public String updateProduct(@RequestBody Inventory inventory){
        return inventoryService.updateProduct(inventory);
    }
}
