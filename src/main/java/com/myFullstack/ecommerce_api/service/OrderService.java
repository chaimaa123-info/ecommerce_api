package com.myFullstack.ecommerce_api.service;

import java.util.List;

import com.myFullstack.ecommerce_api.dto.response.OrderResponse;
import com.myFullstack.ecommerce_api.enums.OrderStatus;

public interface OrderService {
OrderResponse createOrderFromCart(String userEmail);
List<OrderResponse> getUserOrders(String userEmail);
OrderResponse getOrderById(Long orderId, String userEmail);
OrderResponse updateStatus(Long orderId, OrderStatus status);
}