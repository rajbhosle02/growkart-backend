package com.example.GrowKart.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "coupons")
public class OffersAndCoupons {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int couponId;

    private String code;
    private String discountType;   // flat / percentage
    private double discountValue;
    private LocalDate expiryDate;
    private double minOrderValue;

    // getters and setters
}
