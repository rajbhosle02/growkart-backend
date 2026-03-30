package com.example.GrowKart.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "addresses")
public class Address {

    /* ================= FIELDS ================= */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer addressId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @JsonBackReference
    private User user;

    private String addressLine;
    private String city;
    private String state;
    private String pincode;
    private String country;

    /* ================= CONSTRUCTORS ================= */

    public Address() {
    }

    public Address(User user,
                   String addressLine,
                   String city,
                   String state,
                   String pincode,
                   String country) {
        this.user = user;
        this.addressLine = addressLine;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.country = country;
    }

    /* ================= GETTERS & SETTERS ================= */

    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getAddressLine() {
        return addressLine;
    }

    public void setAddressLine(String addressLine) {
        this.addressLine = addressLine;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    /* ================= SAFE TOSTRING ================= */

    @Override
    public String toString() {
        return "Address [addressId=" + addressId +
                ", addressLine=" + addressLine +
                ", city=" + city +
                ", state=" + state +
                ", pincode=" + pincode +
                ", country=" + country + "]";
    }
}
