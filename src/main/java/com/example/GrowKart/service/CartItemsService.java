package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.repository.CartItemsRepo;

@Service
public class CartItemsService {
@Autowired
private CartItemsRepo cartitmesr;
}
