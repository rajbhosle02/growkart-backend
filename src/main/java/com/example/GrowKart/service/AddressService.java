package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.entity.Address;
import com.example.GrowKart.entity.User;
import com.example.GrowKart.repository.AddressRepo;
import com.example.GrowKart.repository.UserRepo;

@Service
public class AddressService {

    @Autowired
    private AddressRepo addressRepo;

    @Autowired
    private UserRepo userRepo;

    /* ---------- GET ADDRESS BY USER ID ---------- */
    public Address getByUserId(Integer userId) {
        return addressRepo.findByUserUserId(userId);
    }

    /* ---------- DELETE ADDRESS ---------- */
    public String delete(Integer addressId) {
        addressRepo.deleteById(addressId);
        return "Address deleted successfully";
    }

    /* ---------- ADD OR UPDATE ADDRESS ---------- */
    public Address addOrUpdate(Integer userId,
                               String addressLine,
                               String city,
                               String state,
                               String pincode,
                               String country) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address existingAddress = addressRepo.findByUserUserId(userId);

        if (existingAddress != null) {
            // UPDATE
            existingAddress.setAddressLine(addressLine);
            existingAddress.setCity(city);
            existingAddress.setState(state);
            existingAddress.setPincode(pincode);
            existingAddress.setCountry(country);

            return addressRepo.save(existingAddress);
        }

        // CREATE NEW
        Address newAddress = new Address(
                user,
                addressLine,
                city,
                state,
                pincode,
                country
        );

        return addressRepo.save(newAddress);
    }
}
