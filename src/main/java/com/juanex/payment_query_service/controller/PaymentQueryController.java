package com.juanex.payment_query_service.controller;

import com.juanex.payment_query_service.dto.PaymentResponse;
import com.juanex.payment_query_service.service.PaymentQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/payment-query")
@RequiredArgsConstructor
public class PaymentQueryController {

    private final PaymentQueryService service;

    @GetMapping
    public Flux<PaymentResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<PaymentResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/customer/{customerId}")
    public Flux<PaymentResponse> findByCustomerId(@PathVariable Long customerId) {
        return service.findByCustomerId(customerId);
    }
}
