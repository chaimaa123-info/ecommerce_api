package com.myFullstack.ecommerce_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemResponse {
private Long cartItemId;
private Long productId;
private String productName;
private Double price;
private Integer quantity;
private Double subtotal;
}