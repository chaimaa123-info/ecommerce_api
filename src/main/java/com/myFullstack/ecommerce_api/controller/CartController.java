package com.myFullstack.ecommerce_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.myFullstack.ecommerce_api.dto.response.CartResponse;
import com.myFullstack.ecommerce_api.service.CartService;
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Tag(name = "Cart", description = "Shopping cart endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class CartController {
    
private final CartService cartService;

@PostMapping("/add")
@Operation(summary = "Add product to cart")
public ResponseEntity<CartResponse> addToCart(
        @RequestParam Long productId,
        @RequestParam Integer quantity,
        Authentication authentication) {
    return ResponseEntity.ok(
            cartService.addToCart(authentication.getName(), productId, quantity));
}

@GetMapping
@Operation(summary = "Get current user cart")
public ResponseEntity<CartResponse> getCart(Authentication authentication) {
    return ResponseEntity.ok(cartService.getCart(authentication.getName()));
}

@DeleteMapping("/{itemId}")
@Operation(summary = "Remove item from cart")
public ResponseEntity<Void> removeItem(@PathVariable Long itemId,
                                        Authentication authentication) {
    cartService.removeFromCart(authentication.getName(), itemId);
    return ResponseEntity.noContent().build();
}

@DeleteMapping("/clear")
@Operation(summary = "Clear entire cart")
public ResponseEntity<Void> clearCart(Authentication authentication) {
    cartService.clearCart(authentication.getName());
    return ResponseEntity.noContent().build();
}
}
