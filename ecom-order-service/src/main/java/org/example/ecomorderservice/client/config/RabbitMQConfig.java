package org.example.ecomorderservice.client.config;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE = "orders.exchange";
    public static final String QUEUE = "inventory.queue";
    public static final String ROUTING_KEY = "order.created";

    @Bean
    public CommandLineRunner initializeRabbitAdmin(AmqpAdmin amqpAdmin) {
        return args -> amqpAdmin.initialize();
    }

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(EXCHANGE, true, false);
    }

    @Bean
    public Queue inventoryQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public Binding inventoryBinding(
            Queue inventoryQueue,
            DirectExchange directExchange) {

        return BindingBuilder.bind(inventoryQueue)
                .to(directExchange)
                .with(ROUTING_KEY);
    }

    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpAdmin amqpAdmin(ConnectionFactory connectionFactory) {
        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
        admin.setAutoStartup(true);
        return admin;
    }
}