package com.juanex.payment_query_service.service.impl;

import com.juanex.payment_query_service.dto.PaymentResponse;
import com.juanex.payment_query_service.entity.Payment;
import com.juanex.payment_query_service.repository.PaymentRepository;
import com.juanex.payment_query_service.service.PaymentQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PaymentQueryServiceImpl implements PaymentQueryService {

    private final PaymentRepository repository;

    @Override
    public Flux<PaymentResponse> findAll() {
        return repository.findAll()
                .map(this::toResponse);
    }

    @Override
    public Mono<PaymentResponse> findById(Long id) {
        return repository.findById(id)
                .map(this::toResponse);
    }

    @Override
    public Flux<PaymentResponse> findByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId)
                .map(this::toResponse);
    }

    private PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getCustomerId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getCreatedAt()
        );
    }
}
