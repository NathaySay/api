package com.demo.address;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface AddressRepository extends MongoRepository<Address, Long> {
    List<Address> findAllByOrderByLabelAsc();

}
