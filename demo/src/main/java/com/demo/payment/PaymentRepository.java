package com.demo.payment;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentRepository extends MongoRepository<Payment, Long> {
    List<Payment> findAllByOrderByPaymentIdAsc();
}
