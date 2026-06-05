package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.model.Payment;
import com.fooddelivery.backend.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    @Autowired private PaymentService paymentService;

    @PostMapping("/process")
    public Payment processPayment(@RequestBody Map<String, Object> body) {
        Long orderId = Long.valueOf(body.get("orderId").toString());
        String method = (String) body.get("method");
        return paymentService.processPayment(orderId, method);
    }

    @GetMapping("/order/{orderId}")
    public Payment getPayment(@PathVariable Long orderId) {
        return paymentService.getPaymentByOrder(orderId);
    }
}