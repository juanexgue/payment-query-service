package com.juanex.payment_query_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        Long customerId,
        BigDecimal amount,
        String status,
        LocalDateTime createdAt
) {
}
