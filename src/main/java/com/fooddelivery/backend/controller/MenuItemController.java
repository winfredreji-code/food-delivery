package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.model.MenuItem;
import com.fooddelivery.backend.model.Restaurant;
import com.fooddelivery.backend.service.MenuItemService;
import com.fooddelivery.backend.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "http://localhost:3000")
public class MenuItemController {

    @Autowired private MenuItemService menuItemService;
    @Autowired private RestaurantService restaurantService;

    @GetMapping("/restaurant/{restaurantId}")
    public List<MenuItem> getMenu(@PathVariable Long restaurantId) {
        return menuItemService.getMenuByRestaurant(restaurantId);
    }

    @PostMapping
    public MenuItem addMenuItem(@RequestBody Map<String, Object> body) {
        MenuItem item = new MenuItem();
        item.setName((String) body.get("name"));
        item.setDescription((String) body.get("description"));
        item.setPrice(Double.valueOf(body.get("price").toString()));
        item.setCategory((String) body.get("category"));
        Long restaurantId = Long.valueOf(body.get("restaurantId").toString());
        item.setRestaurant(restaurantService.getRestaurantById(restaurantId));
        return menuItemService.saveMenuItem(item);
    }

    @GetMapping("/search")
    public List<MenuItem> searchFood(@RequestParam String query) {
        return menuItemService.searchFood(query);
    }

    @DeleteMapping("/{id}")
    public void deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
    }
}