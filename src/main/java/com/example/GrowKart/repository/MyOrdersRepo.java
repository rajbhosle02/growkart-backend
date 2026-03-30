package com.example.GrowKart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.MyOrders;

@Repository
public interface MyOrdersRepo extends JpaRepository<MyOrders, Integer>{
	List<MyOrders> findByUser_UserId(Integer userId);



}
