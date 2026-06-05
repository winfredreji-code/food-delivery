package com.fooddelivery.backend.service;

import com.fooddelivery.backend.model.*;
import com.fooddelivery.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {

    @Autowired private NotificationRepository notificationRepository;
    @Autowired private UserRepository userRepository;

    public Notification createNotification(Long userId, String message, String type) {
        Notification n = new Notification();
        n.setUser(userRepository.findById(userId).orElse(null));
        n.setMessage(message);
        n.setType(type);
        return notificationRepository.save(n);
    }

    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    public Notification markAsRead(Long notificationId) {
        Notification n = notificationRepository.findById(notificationId).orElse(null);
        if (n != null) { n.setIsRead(true); notificationRepository.save(n); }
        return n;
    }
}