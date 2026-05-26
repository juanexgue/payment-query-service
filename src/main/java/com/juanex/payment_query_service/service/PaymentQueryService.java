package com.juanex.payment_query_service.service;

import com.juanex.payment_query_service.dto.PaymentResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PaymentQueryService {
    Flux<PaymentResponse> findAll();

    Mono<PaymentResponse> findById(Long id);

    Flux<PaymentResponse> findByCustomerId(Long customerId);
}
