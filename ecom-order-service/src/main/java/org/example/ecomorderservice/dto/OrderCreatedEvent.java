package org.example.ecomorderservice.dto;

public record OrderCreatedEvent(
        Long orderId,
        Long customerId,
        Long productId,
        int quantity
){}
