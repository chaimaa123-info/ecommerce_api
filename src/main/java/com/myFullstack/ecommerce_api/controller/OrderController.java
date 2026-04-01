package com.myFullstack.ecommerce_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.myFullstack.ecommerce_api.dto.response.OrderResponse;
import com.myFullstack.ecommerce_api.enums.OrderStatus;
import com.myFullstack.ecommerce_api.service.OrderService;

import java.util.List;
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class OrderController {
private final OrderService orderService;

@PostMapping("/checkout")
@Operation(summary = "Create order from cart")
public ResponseEntity<OrderResponse> checkout(Authentication authentication) {
    return ResponseEntity.status(HttpStatus.CREATED)
            .body(orderService.createOrderFromCart(authentication.getName()));
}

@GetMapping("/my-orders")
@Operation(summary = "Get all orders of current user")
public ResponseEntity<List<OrderResponse>> myOrders(Authentication authentication) {
    return ResponseEntity.ok(orderService.getUserOrders(authentication.getName()));
}

@GetMapping("/{id}")
@Operation(summary = "Get order by ID")
public ResponseEntity<OrderResponse> getOne(@PathVariable Long id,
                                             Authentication authentication) {
    return ResponseEntity.ok(orderService.getOrderById(id, authentication.getName()));
}

@PatchMapping("/admin/{id}/status")
@PreAuthorize("hasRole('ADMIN')")
@Operation(summary = "Update order status (Admin only)")
public ResponseEntity<OrderResponse> updateStatus(@PathVariable Long id,
                                                   @RequestParam OrderStatus status) {
    return ResponseEntity.ok(orderService.updateStatus(id, status));
}
}
