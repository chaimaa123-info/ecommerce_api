package com.myFullstack.ecommerce_api.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.myFullstack.ecommerce_api.dto.response.OrderResponse;
import com.myFullstack.ecommerce_api.entity.CartItem;
import com.myFullstack.ecommerce_api.entity.Order;
import com.myFullstack.ecommerce_api.entity.Product;
import com.myFullstack.ecommerce_api.entity.User;
import com.myFullstack.ecommerce_api.enums.OrderStatus;
import com.myFullstack.ecommerce_api.exception.InsufficientStockException;
import com.myFullstack.ecommerce_api.exception.ResourceNotFoundException;
import com.myFullstack.ecommerce_api.repository.CartItemRepository;
import com.myFullstack.ecommerce_api.repository.OrderRepository;
import com.myFullstack.ecommerce_api.repository.ProductRepository;
import com.myFullstack.ecommerce_api.repository.UserRepository;
import com.myFullstack.ecommerce_api.service.EmailService;
import com.myFullstack.ecommerce_api.service.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {
private final OrderRepository orderRepository;
private final CartItemRepository cartItemRepository;
private final ProductRepository productRepository;
private final UserRepository userRepository;
private final EmailService emailService;

@Override
public OrderResponse createOrderFromCart(String userEmail) {
    //Trouver l utilisateur
    User user = getUser(userEmail);
    //Recuperer le panier
    List<CartItem> cartItems = cartItemRepository.findByUser(user);

       if (cartItems.isEmpty()) {
          throw new RuntimeException("Cart is empty. Please add items before checkout.");
    }

    List<Order.OrderItem> orderItems = new ArrayList<>();
    double total = 0;
    // Boucle sur chaque item du panier
    for (CartItem item : cartItems) {
        Product product = item.getProduct();
        // Verifie le stock
        if (product.getStock() < item.getQuantity()) {
            throw new InsufficientStockException(
                    "Insufficient stock for product: " + product.getName() +
                    ". Available: " + product.getStock());
        }
        // Diminue le stock
        product.setStock(product.getStock() - item.getQuantity());
        productRepository.save(product);
        // Ajoute a la liste de la commande
        orderItems.add(new Order.OrderItem(
                product.getId(),
                product.getName(),
                item.getQuantity(),
                product.getPrice()));
        // Calcule le total
        total += product.getPrice() * item.getQuantity();
    } 
    //Creer et sauvegarder la commande
    Order order = Order.builder()
            .user(user)
            .items(orderItems)
            .status(OrderStatus.PENDING)
            .totalAmount(total)
            .build();

    Order savedOrder = orderRepository.save(order);
    //Vider le panier + envoyer l email
    cartItemRepository.deleteAll(cartItems);
    emailService.sendOrderConfirmation(user.getEmail(), user.getName(), savedOrder);

    return toResponse(savedOrder);
}

@Override
@Transactional(readOnly = true)
public List<OrderResponse> getUserOrders(String userEmail) {
    return orderRepository.findByUserOrderByCreatedAtDesc(getUser(userEmail))
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
}

@Override
@Transactional(readOnly = true)
public OrderResponse getOrderById(Long orderId, String userEmail) {
    Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

    if (!order.getUser().getEmail().equals(userEmail)) {
        throw new RuntimeException("Unauthorized: this order does not belong to you");
    }
    return toResponse(order);
}

@Override
public OrderResponse updateStatus(Long orderId, OrderStatus status) {
    Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

    order.setStatus(status);
    Order updated = orderRepository.save(order);
    emailService.sendStatusUpdate(order.getUser().getEmail(), order.getUser().getName(), updated);
    return toResponse(updated);
}

private User getUser(String email) {
    return userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
}

private OrderResponse toResponse(Order order) {
    return new OrderResponse(
            order.getId(),
            order.getStatus().name(),
            order.getTotalAmount(),
            order.getCreatedAt(),
            order.getItems());
}
}
