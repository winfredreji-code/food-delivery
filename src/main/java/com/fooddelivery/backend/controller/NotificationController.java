package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.model.Notification;
import com.fooddelivery.backend.service.NotificationService;
import com.fooddelivery.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:3000")
public class NotificationController {

    @Autowired private NotificationService notificationService;
    @Autowired private UserService userService;

    private Long getCurrentUserId() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.getUserByEmail(email).getId();
    }

    @GetMapping
    public List<Notification> getNotifications() {
        return notificationService.getUserNotifications(getCurrentUserId());
    }

    @PutMapping("/{id}/read")
    public Notification markRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }
}