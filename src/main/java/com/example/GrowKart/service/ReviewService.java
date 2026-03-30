package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.repository.ReviewRepo;

@Service
public class ReviewService {
@Autowired 
private ReviewRepo reviewr;
}
