package com.myFullstack.ecommerce_api.service;

import org.springframework.data.domain.Page;

import com.myFullstack.ecommerce_api.dto.request.ProductRequest;
import com.myFullstack.ecommerce_api.dto.response.ProductResponse;

public interface ProductService {
Page<ProductResponse> getAllProducts(String category, String search, int page, int size, String sortBy);
ProductResponse getById(Long id);
ProductResponse create(ProductRequest request);
ProductResponse update(Long id, ProductRequest request);
void delete(Long id);
}