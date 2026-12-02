package com.demo.menu;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MenuItemRepository extends MongoRepository<MenuItem, Long> {

	List<MenuItem> findAllByOrderByNameAsc();
}
