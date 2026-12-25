package org.example.ecomorderservice.controller;

import org.example.ecomorderservice.services.AsyncOrderService;
import org.example.ecomorderservice.services.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;
    private final AsyncOrderService asyncOrderService;

    public OrderController(OrderService orderService, AsyncOrderService asyncOrderService) {
        this.orderService = orderService;
        this.asyncOrderService = asyncOrderService;
    }

    @PostMapping("/{productId}")
    public String placeOrder(@PathVariable Long productId) throws InterruptedException, ExecutionException {
        return orderService.placeOrder(productId);
    }

    @PostMapping("async/{productId}")
    public String placeOrderAsync(@PathVariable Long productId) throws InterruptedException, ExecutionException {
        return asyncOrderService.placeOrder(productId);

    }
}

