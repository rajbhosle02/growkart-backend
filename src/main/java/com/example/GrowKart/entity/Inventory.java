package com.example.GrowKart.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_log")
public class Inventory{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int inventoryId;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private int quantityChanged;
    private String reason;
    private LocalDateTime date = LocalDateTime.now();

    // getters and setters
}
