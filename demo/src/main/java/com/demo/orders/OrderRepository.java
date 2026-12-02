package com.demo.orders;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, Long> {
    java.util.List<Order> findAllByOrderByOrderIdAsc();
}
