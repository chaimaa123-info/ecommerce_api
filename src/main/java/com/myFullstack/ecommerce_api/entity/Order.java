package com.myFullstack.ecommerce_api.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.myFullstack.ecommerce_api.enums.OrderStatus;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false)
private User user; // qui a commande

@ElementCollection
@CollectionTable(name = "order_items", joinColumns = @JoinColumn(name = "order_id"))
@Builder.Default
private List<OrderItem> items = new ArrayList<>(); // les produits

@Enumerated(EnumType.STRING)
@Builder.Default
private OrderStatus status = OrderStatus.PENDING;

@Column(name = "total_amount")
private Double totalAmount;

@Column(name = "created_at")
@Builder.Default
private LocalDateTime createdAt = LocalDateTime.now();

@Embeddable //Une ligne de produit a l interieur d une commande
@Data
@NoArgsConstructor
@AllArgsConstructor
public static class OrderItem {
    private Long productId;
    private String productName;
    private Integer quantity;
    private Double price;
}
}
