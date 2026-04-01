package com.myFullstack.ecommerce_api.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.myFullstack.ecommerce_api.dto.response.CartItemResponse;
import com.myFullstack.ecommerce_api.dto.response.CartResponse;
import com.myFullstack.ecommerce_api.entity.CartItem;
import com.myFullstack.ecommerce_api.entity.Product;
import com.myFullstack.ecommerce_api.entity.User;
import com.myFullstack.ecommerce_api.exception.InsufficientStockException;
import com.myFullstack.ecommerce_api.exception.ResourceNotFoundException;
import com.myFullstack.ecommerce_api.repository.CartItemRepository;
import com.myFullstack.ecommerce_api.repository.ProductRepository;
import com.myFullstack.ecommerce_api.repository.UserRepository;
import com.myFullstack.ecommerce_api.service.CartService;

import java.util.List;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
private final CartItemRepository cartItemRepository;
private final ProductRepository productRepository;
private final UserRepository userRepository;

@Override
public CartResponse addToCart(String userEmail, Long productId, Integer quantity) {
    User user = getUser(userEmail);
    Product product = productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

    if (product.getStock() < quantity) {
        throw new InsufficientStockException("Not enough stock. Available: " + product.getStock());
    }

    CartItem cartItem = cartItemRepository.findByUserAndProduct(user, product)
            .map(existing -> {
                existing.setQuantity(existing.getQuantity() + quantity);
                return existing;
            })
            .orElse(CartItem.builder()
                    .user(user)
                    .product(product)
                    .quantity(quantity)
                    .build());

    cartItemRepository.save(cartItem);
    return buildCartResponse(user);
}

@Override
public CartResponse getCart(String userEmail) {
    return buildCartResponse(getUser(userEmail));
}

@Override
public void removeFromCart(String userEmail, Long cartItemId) {
    User user = getUser(userEmail);
    CartItem item = cartItemRepository.findById(cartItemId)
            .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

    if (!item.getUser().getId().equals(user.getId())) {
        throw new RuntimeException("Unauthorized: this item does not belong to you");
    }
    cartItemRepository.delete(item);
}

@Override
public void clearCart(String userEmail) {
    User user = getUser(userEmail);
    cartItemRepository.deleteAllByUser(user);
}

private User getUser(String email) {
    return userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
}

private CartResponse buildCartResponse(User user) {
    List<CartItem> items = cartItemRepository.findByUser(user);
    List<CartItemResponse> itemResponses = items.stream()
            .map(item -> new CartItemResponse(
                    item.getId(),
                    item.getProduct().getId(),
                    item.getProduct().getName(),
                    item.getProduct().getPrice(),
                    item.getQuantity(),
                    item.getProduct().getPrice() * item.getQuantity()))
            .collect(Collectors.toList());

    double total = itemResponses.stream()
            .mapToDouble(CartItemResponse::getSubtotal)
            .sum();

    return new CartResponse(itemResponses, total);
}
}
