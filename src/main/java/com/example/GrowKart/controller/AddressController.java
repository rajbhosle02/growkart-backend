package com.example.GrowKart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.GrowKart.entity.Address;
import com.example.GrowKart.service.AddressService;

@RestController
@RequestMapping("/address")
@CrossOrigin(origins = "http://localhost:3000") // React connection
public class AddressController {

    @Autowired
    private AddressService addressService;

    
    @GetMapping("/user/{userId}")
    public Address getByUserId(@PathVariable Integer userId) {
        return addressService.getByUserId(userId);
    }

    
    @DeleteMapping("/{addressId}")
    public String delete(@PathVariable Integer addressId) {
        return addressService.delete(addressId);
    }

   
    @PostMapping("/user/{userId}")
    public Address addOrUpdate(
            @PathVariable Integer userId,
            @RequestParam String addressLine,
            @RequestParam String city,
            @RequestParam String state,
            @RequestParam String pincode,
            @RequestParam String country
    ) {
        return addressService.addOrUpdate(
                userId,
                addressLine,
                city,
                state,
                pincode,
                country
        );
    }
}
