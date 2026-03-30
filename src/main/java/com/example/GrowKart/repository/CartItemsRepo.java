package com.example.GrowKart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.CartItems;

@Repository
public interface  CartItemsRepo extends JpaRepository<CartItems, Integer>{

}
