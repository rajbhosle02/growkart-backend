package com.example.GrowKart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.OffersAndCoupons;

@Repository
public interface OffersAndCoupounsRepo extends JpaRepository<OffersAndCoupons, Integer>{

}
