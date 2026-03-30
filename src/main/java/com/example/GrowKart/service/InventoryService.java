package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.repository.InventoryRepo;

@Service
public class InventoryService {
@Autowired
private InventoryRepo inventoryr;
}
