package com.myFullstack;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.myFullstack.ecommerce_api.dto.response.OrderResponse;
import com.myFullstack.ecommerce_api.entity.CartItem;
import com.myFullstack.ecommerce_api.entity.Order;
import com.myFullstack.ecommerce_api.entity.Product;
import com.myFullstack.ecommerce_api.entity.User;
import com.myFullstack.ecommerce_api.exception.InsufficientStockException;
import com.myFullstack.ecommerce_api.repository.CartItemRepository;
import com.myFullstack.ecommerce_api.repository.OrderRepository;
import com.myFullstack.ecommerce_api.repository.ProductRepository;
import com.myFullstack.ecommerce_api.repository.UserRepository;
import com.myFullstack.ecommerce_api.service.EmailService;
import com.myFullstack.ecommerce_api.service.impl.OrderServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {
@Mock private OrderRepository orderRepository;
@Mock private CartItemRepository cartItemRepository;
@Mock private ProductRepository productRepository;
@Mock private UserRepository userRepository;
@Mock private EmailService emailService;
@InjectMocks private OrderServiceImpl orderService;

@Test
void createOrder_ShouldDecreaseStock_AndSendEmail() {
    User user = User.builder().id(1L).email("test@test.com").name("Test User").build();
    Product product = Product.builder().id(1L).name("Laptop").price(999.0).stock(10).build();
    CartItem cartItem = CartItem.builder().id(1L).user(user).product(product).quantity(2).build();

    when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));
    when(cartItemRepository.findByUser(user)).thenReturn(List.of(cartItem));
    when(orderRepository.save(any(Order.class))).thenAnswer(inv -> {
        Order o = inv.getArgument(0);
        o.setId(1L);
        return o;
    });

    OrderResponse response = orderService.createOrderFromCart("test@test.com");

    assertEquals(1998.0, response.getTotalAmount());
    verify(productRepository).save(argThat(p -> p.getStock() == 8));
    verify(emailService).sendOrderConfirmation(
            eq("test@test.com"), eq("Test User"), any(Order.class));
    verify(cartItemRepository).deleteAll(anyList());
}

@Test
void createOrder_ShouldThrow_WhenCartIsEmpty() {
    User user = User.builder().id(1L).email("test@test.com").build();
    when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));
    when(cartItemRepository.findByUser(user)).thenReturn(List.of());

    assertThrows(RuntimeException.class,
            () -> orderService.createOrderFromCart("test@test.com"));
}

@Test
void createOrder_ShouldThrow_WhenInsufficientStock() {
    User user = User.builder().id(1L).email("test@test.com").build();
    Product product = Product.builder().id(1L).name("Laptop").price(999.0).stock(1).build();
    CartItem cartItem = CartItem.builder().user(user).product(product).quantity(5).build();

    when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));
    when(cartItemRepository.findByUser(user)).thenReturn(List.of(cartItem));

    assertThrows(InsufficientStockException.class,
            () -> orderService.createOrderFromCart("test@test.com"));
}
}
