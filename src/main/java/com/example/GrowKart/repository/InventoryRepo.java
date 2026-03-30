package com.example.GrowKart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, Integer> {

}
