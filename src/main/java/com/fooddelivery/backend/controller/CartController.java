package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.model.Cart;
import com.fooddelivery.backend.service.CartService;
import com.fooddelivery.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired private CartService cartService;
    @Autowired private UserService userService;

    private Long getCurrentUserId() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userService.getUserByEmail(email).getId();
    }

    @GetMapping
    public Cart getCart() {
        return cartService.getCart(getCurrentUserId());
    }

    @PostMapping("/add")
    public Cart addToCart(@RequestBody Map<String, Object> body) {
        Long menuItemId = Long.valueOf(body.get("menuItemId").toString());
        Integer quantity = Integer.valueOf(body.get("quantity").toString());
        return cartService.addToCart(getCurrentUserId(), menuItemId, quantity);
    }

    @DeleteMapping("/remove/{cartItemId}")
    public void removeFromCart(@PathVariable Long cartItemId) {
        cartService.removeFromCart(cartItemId);
    }

    @DeleteMapping("/clear")
    public void clearCart() {
        cartService.clearCart(getCurrentUserId());
    }
}