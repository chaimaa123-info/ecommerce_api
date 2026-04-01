package com.myFullstack.ecommerce_api.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myFullstack.ecommerce_api.entity.CartItem;
import com.myFullstack.ecommerce_api.entity.Product;
import com.myFullstack.ecommerce_api.entity.User;

import java.util.List;
import java.util.Optional;

@Repository

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
List<CartItem> findByUser(User user);
Optional<CartItem> findByUserAndProduct(User user, Product product);
void deleteAllByUser(User user);
}
