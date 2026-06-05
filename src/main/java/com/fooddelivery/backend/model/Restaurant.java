package com.fooddelivery.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "restaurants")
@Data
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String cuisine;
    private String address;
    private String phone;
    private Double rating;
    private Boolean isOpen = true;
    private String imageUrl;
    private Integer deliveryTime;
    private Double deliveryFee;
}