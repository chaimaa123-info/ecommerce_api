package com.myFullstack.ecommerce_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myFullstack.ecommerce_api.entity.Product;

@Repository

public interface ProductRepository extends JpaRepository<Product, Long> {
    
Page<Product> findByCategory(String category, Pageable pageable);
Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
Page<Product> findByCategoryAndNameContainingIgnoreCase(String category, String name, Pageable pageable);
}