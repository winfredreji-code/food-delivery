package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.model.Order;
import com.fooddelivery.backend.service.OrderService;
import com.fooddelivery.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    @Autowired private OrderService orderService;
    @Autowired private UserService userService;

    private Long getCurrentUserId() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.getUserByEmail(email).getId();
    }

    @PostMapping("/place")
    public Order placeOrder(@RequestBody Map<String, Object> body) {
        Long restaurantId = Long.valueOf(body.get("restaurantId").toString());
        String address = (String) body.get("deliveryAddress");
        return orderService.placeOrder(getCurrentUserId(), restaurantId, address);
    }

    @GetMapping
    public List<Order> getMyOrders() {
        return orderService.getUserOrders(getCurrentUserId());
    }

    @GetMapping("/{orderId}")
    public Order getOrder(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }

    @PutMapping("/{orderId}/status")
    public Order updateStatus(@PathVariable Long orderId, @RequestBody Map<String, String> body) {
        return orderService.updateOrderStatus(orderId, body.get("status"));
    }
}