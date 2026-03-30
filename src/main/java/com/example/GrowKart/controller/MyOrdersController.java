package com.example.GrowKart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.GrowKart.entity.MyOrders;
import com.example.GrowKart.service.MyOrdersService;

@RestController
@RequestMapping("/myorders")
@CrossOrigin("*")
public class MyOrdersController {

    @Autowired
    private MyOrdersService myorderss;

    @GetMapping("/getall")
    public List<MyOrders> all() {
        return myorderss.all();
    }

    @GetMapping("/get/{id}")
    public MyOrders get1(@PathVariable Integer id) {
        return myorderss.get1(id);
    }

    @GetMapping("/user/{userId}")
    public List<MyOrders> getOrdersByUser(@PathVariable Integer userId) {
        return myorderss.getOrdersByUserId(userId);
    }

    @PostMapping("/add")
    public MyOrders add1(@RequestBody MyOrders orders) {
        return myorderss.add1(orders);
    }

    @DeleteMapping("/delete/{id}")
    public String delete1(@PathVariable Integer id) {
        myorderss.delete1(id);
        return "Order deleted Successfully";
    }
    @PutMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Integer id) {

        MyOrders order = myorderss.getById(id);

        if (order == null) {
            return "Order not found";
        }

        order.setOrderStatus("CANCELLED");
        order.setPaymentStatus("REFUND_INITIATED");

        myorderss.save(order);

        return "Your order has been cancelled successfully. The refund amount will be credited to your bank account within 3–5 business days.";
    }

}
