package com.example.GrowKart.repository;

import com.example.GrowKart.entity.*;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

	

	

	

	

	Optional<User> findByEmail(String email);
}

