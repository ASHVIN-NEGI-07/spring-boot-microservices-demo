package org.example.ecomorderservice.client;

import org.example.ecomorderservice.client.config.InventoryFeignClientConfig;
import org.example.ecomorderservice.dto.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ecom-inventory-service",
        configuration = InventoryFeignClientConfig.class
)
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    Inventory getInventory(@PathVariable("productId") Long productId);

    @PostMapping("inventory")
    String updateInventory(@RequestBody Inventory inventory);
}
