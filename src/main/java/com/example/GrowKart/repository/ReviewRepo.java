package com.example.GrowKart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.Review;

@Repository
public interface ReviewRepo extends JpaRepository<Review, Integer> {

}
