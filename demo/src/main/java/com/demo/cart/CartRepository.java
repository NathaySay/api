package com.demo.cart;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface CartRepository extends MongoRepository<Cart, Long> {

    List<Cart> findAllByOrderByIdAsc();
}
