package com.myFullstack.ecommerce_api.service;

import com.myFullstack.ecommerce_api.entity.Order;

public interface EmailService {
void sendOrderConfirmation(String to, String name, Order order);
void sendStatusUpdate(String to, String name, Order order);
}