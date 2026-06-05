package com.fooddelivery.backend.service;

import com.fooddelivery.backend.model.*;
import com.fooddelivery.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private NotificationService notificationService;

    public Payment processPayment(Long orderId, String method) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) return null;

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setMethod(method);
        payment.setStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaidAt(LocalDateTime.now());

        order.setStatus("CONFIRMED");
        orderRepository.save(order);

        notificationService.createNotification(
            order.getUser().getId(),
            "Payment of $" + order.getTotalAmount() + " successful!", "PAYMENT");

        return paymentRepository.save(payment);
    }

    public Payment getPaymentByOrder(Long orderId) {
        return paymentRepository.findByOrderId(orderId).orElse(null);
    }
}