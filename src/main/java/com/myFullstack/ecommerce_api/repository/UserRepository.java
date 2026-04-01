package com.myFullstack.ecommerce_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myFullstack.ecommerce_api.entity.User;

@Repository

public interface UserRepository extends JpaRepository<User, Long> {
    
Optional<User> findByEmail(String email);
boolean existsByEmail(String email);
}
