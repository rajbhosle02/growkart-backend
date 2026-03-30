package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.repository.OffersAndCoupounsRepo;

@Service
public class OffersAndCoupounsService {

	@Autowired
	private OffersAndCoupounsRepo offersandcoupounsr;
}
