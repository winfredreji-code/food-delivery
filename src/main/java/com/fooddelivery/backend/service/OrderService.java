package com.fooddelivery.backend.service;

import com.fooddelivery.backend.model.*;
import com.fooddelivery.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private OrderItemRepository orderItemRepository;
    @Autowired private CartService cartService;
    @Autowired private UserRepository userRepository;
    @Autowired private RestaurantRepository restaurantRepository;
    @Autowired private NotificationService notificationService;

    public Order placeOrder(Long userId, Long restaurantId, String deliveryAddress) {
        Cart cart = cartService.getCart(userId);
        if (cart.getItems() == null || cart.getItems().isEmpty()) return null;

        Order order = new Order();
        order.setUser(userRepository.findById(userId).orElse(null));
        order.setRestaurant(restaurantRepository.findById(restaurantId).orElse(null));
        order.setDeliveryAddress(deliveryAddress);
        order.setEstimatedDelivery(LocalDateTime.now().plusMinutes(45));

        double total = 0;
        Order savedOrder = orderRepository.save(order);

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(savedOrder);
            oi.setMenuItem(cartItem.getMenuItem());
            oi.setQuantity(cartItem.getQuantity());
            oi.setPrice(cartItem.getMenuItem().getPrice());
            total += cartItem.getMenuItem().getPrice() * cartItem.getQuantity();
            orderItems.add(oi);
        }
        orderItemRepository.saveAll(orderItems);
        savedOrder.setTotalAmount(total);
        orderRepository.save(savedOrder);
        cartService.clearCart(userId);

        notificationService.createNotification(userId,
            "Your order has been placed successfully!", "ORDER");

        return savedOrder;
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }

    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order != null) {
            order.setStatus(status);
            orderRepository.save(order);
            notificationService.createNotification(
                order.getUser().getId(),
                "Your order status updated to: " + status, "ORDER");
        }
        return order;
    }
}