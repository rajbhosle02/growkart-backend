package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.repository.PlantDetailsRepo;

@Service
public class PlantDetailsService {
@Autowired
private PlantDetailsRepo plantdetailsr;
}
