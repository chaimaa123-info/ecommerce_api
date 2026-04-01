package com.myFullstack.ecommerce_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.myFullstack.ecommerce_api.dto.request.ProductRequest;
import com.myFullstack.ecommerce_api.dto.response.ProductResponse;
import com.myFullstack.ecommerce_api.service.ProductService;
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Product management endpoints")
public class ProductController {
    
private final ProductService productService;

@GetMapping
@Operation(summary = "Get all products with filters and pagination")
public ResponseEntity<Page<ProductResponse>> getAll(
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String search,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "name") String sortBy) {
    return ResponseEntity.ok(productService.getAllProducts(category, search, page, size, sortBy));
}

@GetMapping("/{id}")
@Operation(summary = "Get product by ID")
public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
    return ResponseEntity.ok(productService.getById(id));
}

@PostMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
@Operation(summary = "Create a product (Admin only)", security = @SecurityRequirement(name = "Bearer Authentication"))
public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(request));
}

@PutMapping("/admin/{id}")
@PreAuthorize("hasRole('ADMIN')")
@Operation(summary = "Update a product (Admin only)", security = @SecurityRequirement(name = "Bearer Authentication"))
public ResponseEntity<ProductResponse> update(@PathVariable Long id,
                                               @Valid @RequestBody ProductRequest request) {
    return ResponseEntity.ok(productService.update(id, request));
}

@DeleteMapping("/admin/{id}")
@PreAuthorize("hasRole('ADMIN')")
@Operation(summary = "Delete a product (Admin only)", security = @SecurityRequirement(name = "Bearer Authentication"))
public ResponseEntity<Void> delete(@PathVariable Long id) {
    productService.delete(id);
    return ResponseEntity.noContent().build();
}
}
