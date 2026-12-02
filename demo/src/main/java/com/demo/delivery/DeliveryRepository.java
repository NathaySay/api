package com.demo.delivery;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface DeliveryRepository extends MongoRepository<Delivery, Long> {
    List<Delivery> findAllByOrderByDeliveryIdAsc();
}
