package com.jairojunior.ordersprocessor.messaging;

import com.jairojunior.ordersprocessor.domain.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);

    @KafkaListener(topics = "${app.kafka.topics.order-created}", groupId = "${spring.kafka.consumer.group-id}")
    public void onOrderCreated(OrderCreatedEvent event) {
        log.info(
                "Pedido processado. orderId={}, customerId={}, totalAmount={}, createdAt={}",
                event.orderId(),
                event.customerId(),
                event.totalAmount(),
                event.createdAt()
        );
    }
}
