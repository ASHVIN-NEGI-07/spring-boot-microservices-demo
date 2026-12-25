package org.example.ecomorderservice.services;

import com.netflix.appinfo.InstanceInfo;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.example.ecomorderservice.client.InventoryClient;
import org.example.ecomorderservice.dto.Inventory;
import org.example.ecomorderservice.exceptions.MyCustomRuntimeException;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class OrderService {

    private final InventoryClient inventoryClient;
    private final RestTemplate restTemplate;
    private final RestClient restClient;
    private final DiscoveryClient discoveryClient;
    private final InventoryService inventoryService;

    public OrderService(InventoryClient inventoryClient, RestTemplate restTemplate, RestClient restClient, DiscoveryClient discoveryClient, InventoryService inventoryService) {
        this.inventoryClient = inventoryClient;
        this.restTemplate = restTemplate;
        this.restClient = restClient;
        this.discoveryClient = discoveryClient;
        this.inventoryService = inventoryService;
    }

    public String placeOrder(Long productId) throws ExecutionException, InterruptedException {
        // TODO  call inventory service to check stock

          // Discovery Client example
//        List<ServiceInstance> instances = discoveryClient.getInstances("ecom-order-service");
//        ServiceInstance instance = instances.get(0);
//        URI uri = instance.getUri();

        // Rest Template Example
//        String response = restTemplate.getForObject(
//                "http://localhost:8081/inventory/" + productId,
//                String.class
//        );

//        ResponseEntity<Inventory> entity = restClient.get()
//                .uri("http://localhost:8081/inventory/{productId}", productId)
//                .retrieve()
//                .onStatus(HttpStatusCode::is4xxClientError,((request, response) -> {
//                    throw new MyCustomRuntimeException(response.getStatusCode(),response.getHeaders());
//                }))
//                .toEntity(Inventory.class);
        
        
        /*
     // Exchange Example For Demo
     Object exchange = restClient.get()
                .uri("http://localhost:8081/inventory/{productId}", productId)
                .exchange(((clientRequest, clientResponse) ->
                {
                    if (clientResponse.getStatusCode().is4xxClientError()) {
                        throw new MyCustomRuntimeException(clientResponse.getStatusCode(), clientResponse.getHeaders());
                    } else {
                        return clientResponse.getBody();
                    }
                }));*/

        Inventory inventory = inventoryService.getInventory(productId).get();
        int quantity = inventory.getQuantity();

        // updateInventory(entity.getBody());  // this gives the inventory object to the method as argument

        updateInventory(inventory);

        return quantity > 0 ?
                "Order Placed Successfully" :
                "Product Out Of Stock";
    }

    private void updateInventory(Inventory inventory) {

        if(inventory.getQuantity() <= 0){
            return;
        }

        inventory.setQuantity(inventory.getQuantity() - 1);
        inventoryClient.updateInventory(inventory);

//        restClient.post()
//                  .uri("http://localhost:8081/inventory")
//                  .body(inventory)
//                  .retrieve()
//                  .toBodilessEntity();
    }
}
