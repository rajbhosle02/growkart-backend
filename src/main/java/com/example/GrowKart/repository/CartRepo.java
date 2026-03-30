package com.example.GrowKart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.Cart;
import com.example.GrowKart.entity.Product;
import com.example.GrowKart.entity.User;

@Repository
public interface CartRepo extends JpaRepository<Cart, Integer> {

	Cart findByUserAndProduct(User user, Product product);

	List<Cart> findByUserUserId(int userId);



	

}
