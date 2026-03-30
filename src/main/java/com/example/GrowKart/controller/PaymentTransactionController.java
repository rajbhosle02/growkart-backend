package com.example.GrowKart.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.GrowKart.entity.OrderTransactionDetails;
import com.example.GrowKart.service.OrderService;

@RestController
@CrossOrigin(origins = "*")
public class PaymentTransactionController {
   
	

	    @Autowired
	    private OrderService orderservices;
	    
	    @GetMapping("/getTransaction/{amount}")
	    public OrderTransactionDetails getTransaction(@PathVariable(name="amount") double amount) {
	        OrderTransactionDetails transactionDetails = orderservices.orderCreateTransaction(amount);
	   if (transactionDetails != null) {
	   return transactionDetails;
	   } else {
	   // Handle error case
	   return null; // Return an error response, or you could throw a custom exception
	   }
	   }
	}