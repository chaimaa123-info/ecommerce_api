package com.myFullstack.ecommerce_api.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.myFullstack.ecommerce_api.dto.request.ProductRequest;
import com.myFullstack.ecommerce_api.dto.response.ProductResponse;
import com.myFullstack.ecommerce_api.entity.Product;
import com.myFullstack.ecommerce_api.exception.ResourceNotFoundException;
import com.myFullstack.ecommerce_api.repository.ProductRepository;
import com.myFullstack.ecommerce_api.service.ProductService;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
private final ProductRepository productRepository;

@Override
public Page<ProductResponse> getAllProducts(String category, String search,
                                            int page, int size, String sortBy) {
    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
    Page<Product> products;

    if (category != null && search != null) {
        products = productRepository.findByCategoryAndNameContainingIgnoreCase(category, search, pageable);
    } else if (category != null) {
        products = productRepository.findByCategory(category, pageable);
    } else if (search != null) {
        products = productRepository.findByNameContainingIgnoreCase(search, pageable);
    } else {
        products = productRepository.findAll(pageable);
    }
    return products.map(this::toResponse);
}

@Override
public ProductResponse getById(Long id) {
    Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    return toResponse(product);
}

@Override
public ProductResponse create(ProductRequest request) {
    Product product = Product.builder()
            .name(request.getName())
            .description(request.getDescription())
            .price(request.getPrice())
            .stock(request.getStock())
            .category(request.getCategory())
            .imageUrl(request.getImageUrl())
            .build();
    return toResponse(productRepository.save(product));
}

@Override
public ProductResponse update(Long id, ProductRequest request) {
    Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    product.setName(request.getName());
    product.setDescription(request.getDescription());
    product.setPrice(request.getPrice());
    product.setStock(request.getStock());
    product.setCategory(request.getCategory());
    product.setImageUrl(request.getImageUrl());
    return toResponse(productRepository.save(product));
}

@Override
public void delete(Long id) {
    productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    productRepository.deleteById(id);
}

private ProductResponse toResponse(Product p) {
    return new ProductResponse(
            p.getId(), p.getName(), p.getDescription(),
            p.getPrice(), p.getStock(), p.getCategory(), p.getImageUrl());
}
}
