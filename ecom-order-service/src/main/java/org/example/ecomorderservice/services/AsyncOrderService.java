package org.example.ecomorderservice.services;

import org.example.ecomorderservice.dto.OrderCreatedEvent;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class AsyncOrderService {

    private final RabbitTemplate rabbitTemplate;

    public AsyncOrderService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public String placeOrder(Long productId) {
        OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(1L, 1L, productId, 1);
        CorrelationData correlationData = new CorrelationData("order-1");
        rabbitTemplate.convertAndSend(
                "orders.exchange",
                "order.created",
                orderCreatedEvent,
                correlationData);

        correlationData.getFuture().whenComplete((confirm,ex) -> {
            if(ex != null){
                System.out.println("Failed to send message: " + ex.getMessage());
            }
            else if(confirm.isAck()){
                System.out.println("Message confirmed by RabbitMQ");
            }
            else{
                System.out.println("Message NACK " + confirm.getReason());
            }
        });

        return "Async order placed successfully for product: " + productId;
    }
}
