package com.myFullstack.ecommerce_api.service;

import com.myFullstack.ecommerce_api.dto.response.CartResponse;

public interface CartService {
CartResponse addToCart(String userEmail, Long productId, Integer quantity);
CartResponse getCart(String userEmail);
void removeFromCart(String userEmail, Long cartItemId);
void clearCart(String userEmail);
}