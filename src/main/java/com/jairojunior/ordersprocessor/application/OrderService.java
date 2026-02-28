package com.jairojunior.ordersprocessor.application;

import com.jairojunior.ordersprocessor.config.KafkaTopicsProperties;
import com.jairojunior.ordersprocessor.domain.CreateOrderRequest;
import com.jairojunior.ordersprocessor.domain.OrderCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class OrderService {

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private final KafkaTopicsProperties topics;

    public OrderService(
            KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate,
            KafkaTopicsProperties topics
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topics = topics;
    }

    public OrderCreatedEvent createOrder(CreateOrderRequest request) {
        OrderCreatedEvent event = new OrderCreatedEvent(
                request.orderId(),
                request.customerId(),
                request.totalAmount(),
                Instant.now()
        );

        kafkaTemplate.send(topics.orderCreated(), event.orderId(), event);
        return event;
    }
}
