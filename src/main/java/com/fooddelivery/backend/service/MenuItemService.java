package com.fooddelivery.backend.service;

import com.fooddelivery.backend.model.MenuItem;
import com.fooddelivery.backend.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MenuItemService {

    @Autowired private MenuItemRepository menuItemRepository;

    public List<MenuItem> getMenuByRestaurant(Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    public MenuItem saveMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> searchFood(String query) {
        return menuItemRepository.findByNameContainingIgnoreCase(query);
    }

    public void deleteMenuItem(Long id) {
        menuItemRepository.deleteById(id);
    }
}