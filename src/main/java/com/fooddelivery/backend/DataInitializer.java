package com.fooddelivery.backend;

import com.fooddelivery.backend.model.*;
import com.fooddelivery.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private RestaurantRepository restaurantRepository;
    @Autowired private MenuItemRepository menuItemRepository;

    @Override
    public void run(String... args) {
        Restaurant r1 = new Restaurant();
        r1.setName("Pizza Palace"); r1.setCuisine("Italian");
        r1.setAddress("123 Main St"); r1.setRating(4.5);
        r1.setDeliveryTime(30); r1.setDeliveryFee(2.99);
        restaurantRepository.save(r1);

        Restaurant r2 = new Restaurant();
        r2.setName("Burger Barn"); r2.setCuisine("American");
        r2.setAddress("456 Oak Ave"); r2.setRating(4.2);
        r2.setDeliveryTime(25); r2.setDeliveryFee(1.99);
        restaurantRepository.save(r2);

        Restaurant r3 = new Restaurant();
        r3.setName("Sushi Spot"); r3.setCuisine("Japanese");
        r3.setAddress("789 Pine Rd"); r3.setRating(4.8);
        r3.setDeliveryTime(40); r3.setDeliveryFee(3.99);
        restaurantRepository.save(r3);

        MenuItem m1 = new MenuItem();
        m1.setName("Margherita Pizza"); m1.setDescription("Classic tomato and cheese");
        m1.setPrice(12.99); m1.setCategory("Pizza"); m1.setRestaurant(r1);
        menuItemRepository.save(m1);

        MenuItem m2 = new MenuItem();
        m2.setName("Pepperoni Pizza"); m2.setDescription("Loaded with pepperoni");
        m2.setPrice(14.99); m2.setCategory("Pizza"); m2.setRestaurant(r1);
        menuItemRepository.save(m2);

        MenuItem m3 = new MenuItem();
        m3.setName("Classic Burger"); m3.setDescription("Beef patty with lettuce tomato");
        m3.setPrice(9.99); m3.setCategory("Burger"); m3.setRestaurant(r2);
        menuItemRepository.save(m3);

        MenuItem m4 = new MenuItem();
        m4.setName("Cheese Burger"); m4.setDescription("Double cheese beef burger");
        m4.setPrice(11.99); m4.setCategory("Burger"); m4.setRestaurant(r2);
        menuItemRepository.save(m4);

        MenuItem m5 = new MenuItem();
        m5.setName("Salmon Roll"); m5.setDescription("Fresh salmon sushi roll");
        m5.setPrice(16.99); m5.setCategory("Sushi"); m5.setRestaurant(r3);
        menuItemRepository.save(m5);
    }
}