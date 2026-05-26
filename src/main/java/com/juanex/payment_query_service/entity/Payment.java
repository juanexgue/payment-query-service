package com.juanex.payment_query_service.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("payments")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    @Id
    private Long id;

    private Long customerId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;
}
