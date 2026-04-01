package com.myFullstack.ecommerce_api.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.myFullstack.ecommerce_api.entity.Order;
import com.myFullstack.ecommerce_api.service.EmailService;
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {
private final JavaMailSender mailSender;

@Override
public void sendOrderConfirmation(String to, String name, Order order) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setTo(to);
    message.setSubject("Order Confirmed #" + order.getId());
    message.setText(
            "Hello " + name + ",\n\n" +
            "Your order #" + order.getId() + " has been confirmed!\n" +
            "Total Amount: $" + String.format("%.2f", order.getTotalAmount()) + "\n" +
            "Status: " + order.getStatus() + "\n\n" +
            "Thank you for shopping with us!\n" +
            "E-Commerce Team"
    );
    mailSender.send(message);
}

@Override
public void sendStatusUpdate(String to, String name, Order order) {
    SimpleMailMessage message = new SimpleMailMessage();
    message.setTo(to);
    message.setSubject("Order #" + order.getId() + " Status Updated");
    message.setText(
            "Hello " + name + ",\n\n" +
            "Your order #" + order.getId() + " status has been updated to: " +
            order.getStatus() + "\n\n" +
            "Thank you for shopping with us!\n" +
            "E-Commerce Team"
    );
    mailSender.send(message);
}
}
