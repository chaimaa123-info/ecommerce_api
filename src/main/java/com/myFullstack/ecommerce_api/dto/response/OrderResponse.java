package com.myFullstack.ecommerce_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

import com.myFullstack.ecommerce_api.entity.Order;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
private Long id;
private String status;
private Double totalAmount;
private LocalDateTime createdAt;
private List<Order.OrderItem> items;
}
