package com.example.GrowKart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.GrowKart.service.PlantDetailsService;

@RestController
@RequestMapping("/Plantdetails")
public class PlantDetailsController {

	@Autowired
	private PlantDetailsService plantdetailss;
}
