package com.demo.auth;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuthAccountRepository extends MongoRepository<AuthAccount, Long> {
    Optional<AuthAccount> findByUserEmailIgnoreCase(String email);
}
