package com.example.GrowKart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.PlantDetails;

@Repository
public interface PlantDetailsRepo extends JpaRepository<PlantDetails, Integer>{

}
