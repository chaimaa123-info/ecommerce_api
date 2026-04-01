package com.myFullstack.ecommerce_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myFullstack.ecommerce_api.entity.Order;
import com.myFullstack.ecommerce_api.entity.User;

@Repository

public interface OrderRepository extends JpaRepository<Order, Long> {
List<Order> findByUserOrderByCreatedAtDesc(User user);

//SELECT * FROM orders WHERE user_id = ?
//ORDER BY created_at DESC
}
