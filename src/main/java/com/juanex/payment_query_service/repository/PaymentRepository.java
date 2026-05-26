package com.juanex.payment_query_service.repository;

import com.juanex.payment_query_service.entity.Payment;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface PaymentRepository extends ReactiveCrudRepository<Payment, Long> {
    Flux<Payment> findByCustomerId(Long customerId);
}
