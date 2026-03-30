package com.example.GrowKart.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.entity.MyOrders;
import com.example.GrowKart.entity.User;
import com.example.GrowKart.repository.MyOrdersRepo;
import com.example.GrowKart.repository.ProductRepo;
import com.example.GrowKart.repository.UserRepo;

@Service
public class MyOrdersService {

    @Autowired
    private MyOrdersRepo myordersr;

    @Autowired
    private UserRepo userRepo;
    
    @Autowired
    private ProductRepo productrepo;

    // ✅ Get all orders
    public List<MyOrders> all() {
        return myordersr.findAll();
    }

    // ✅ Get single order
    public MyOrders get1(Integer id) {
        return myordersr.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // ✅ Get orders by user
    public List<MyOrders> getOrdersByUserId(Integer userId) {
        return myordersr.findByUser_UserId(userId);
    }

    // ✅ Add order
    public MyOrders add1(MyOrders order) {

        if (order.getUser() == null) {
            throw new RuntimeException("User required");
        }

        if (order.getProducts() == null || order.getProducts().isEmpty()) {
            throw new RuntimeException("At least one product required");
        }

        if (order.getTotalAmount() <= 0) {
            throw new RuntimeException("Total amount must be greater than 0");
        }

        // ✅ Fetch user from DB
        User user = userRepo.findById(order.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Fetch products from DB using IDs
        List<Integer> productIds = order.getProducts()
                .stream()
                .map(p -> p.getProductId())
                .toList();

        var products = productrepo.findAllById(productIds);

        // ✅ Set correct objects
        order.setUser(user);
        order.setProducts(products);
        order.setOrderStatus("Booked");
        order.setPaymentStatus("PAID");
        order.setOrderDate(LocalDateTime.now());

        return myordersr.save(order);
    }


    // ✅ Delete order
    public void delete1(Integer id) {
        if (!myordersr.existsById(id)) {
            throw new RuntimeException("Order not found");
        }
        myordersr.deleteById(id);
    }
    
    public MyOrders getById(Integer id) {
        return myordersr.findById(id).orElse(null);
    }

    public void save(MyOrders order) {
        myordersr.save(order);
    }


}
