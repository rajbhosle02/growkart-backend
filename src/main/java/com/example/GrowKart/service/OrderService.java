package com.example.GrowKart.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.GrowKart.entity.OrderTransactionDetails;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class OrderService {

//	@Value("${razorpay.key}")
//     private String key;
	
	private static final String KEY="rzp_test_S6y1AHRWux0sx0";
	private static final String KEY_SECRET="5Zvss6w1RRC9Obz0VM9W64HI";
	private static final String CURRENCY="INR";
	public OrderTransactionDetails orderCreateTransaction(double amount)
	{
	try {
	JSONObject jsonObject=new JSONObject();
	jsonObject.put("amount", amount*100);
	jsonObject.put("currency", CURRENCY);
	RazorpayClient razorpayClient=new RazorpayClient(KEY,

	KEY_SECRET);

	Order order= razorpayClient.orders.create(jsonObject);
	return orderTransaction(order);
	} catch (Exception e) {
	// TODO Auto-generated catch block
	System.out.println(e.getMessage());
	}
	return null;
	}
	private OrderTransactionDetails orderTransaction(Order order)
	{
	String orderid=order.get("id");
	String currency=order.get("currency");
	int amount=order.get("amount");
	OrderTransactionDetails orderTransactionDetails=new

	OrderTransactionDetails(orderid, currency, amount,KEY);

	return orderTransactionDetails;
	}
	
	}
