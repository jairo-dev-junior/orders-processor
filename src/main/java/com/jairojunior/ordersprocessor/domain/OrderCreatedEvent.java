package com.jairojunior.ordersprocessor.domain;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderCreatedEvent(
        String orderId,
        String customerId,
        BigDecimal totalAmount,
        Instant createdAt
) {
}
