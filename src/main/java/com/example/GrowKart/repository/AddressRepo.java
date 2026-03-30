package com.example.GrowKart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.GrowKart.entity.Address;
@Repository
public interface AddressRepo  extends JpaRepository<Address, Integer>{
	Address findByUserUserId(Integer userId);
}
