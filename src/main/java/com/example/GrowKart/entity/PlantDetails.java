package com.example.GrowKart.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plant_details")
public class PlantDetails {

    @Id
    private int plantId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "plant_id")
    private Product product;

    private String sunlightRequirement;
    private String waterRequirement;
    private String plantHeight;
    private String growthRate;
    private String plantType;   // indoor / outdoor
    private String season;

    // getters and setters
}
