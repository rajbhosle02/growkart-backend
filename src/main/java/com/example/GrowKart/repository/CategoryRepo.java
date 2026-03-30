package com.example.GrowKart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.Category;
import com.example.GrowKart.entity.Product;

@Repository
public interface  CategoryRepo extends JpaRepository<Category, Integer> {

	static Optional<Product> findById(Long categoryId) {
		
		
		// TODO Auto-generated method stub
		return null;
	}

}
