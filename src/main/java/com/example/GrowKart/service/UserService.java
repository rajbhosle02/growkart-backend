package com.example.GrowKart.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.GrowKart.entity.User;
import com.example.GrowKart.repository.UserRepo;
import com.example.GrowKart.entity.UserStatus;

@Service
public class UserService {

    @Autowired
    private UserRepo userr;

    @Autowired
    private Emailservice es;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= GET USER =================
    public User get1(Integer Id) {
        return userr.findById(Id).orElse(null);
    }

    // ================= GET ALL USERS =================
    public List<User> getalluser() {
        return userr.findAll();
    }

    // ================= ADD USER (REGISTER) =================
    public void add1(User u) {

        u.setRole("USER");
        u.setStatus(UserStatus.ACTIVE);
        u.setCreatedAt(LocalDateTime.now());
        u.setPassword(passwordEncoder.encode(u.getPassword()));

        userr.save(u);

        try {
            String subject = "Welcome to GrowKart";
            String message = "Hi " + u.getName() + ",\n\n" +
                    "Welcome to GrowKart!\n\n" +
                    "GrowKart Team";

            es.sendEmail(u.getEmail(), subject, message);
        } catch (Exception e) {
            System.out.println("Email failed but user saved.");
        }
    }

    // ================= DELETE USER =================
    public boolean delete1(Integer Id) {
        if (!userr.existsById(Id)) return false;
        userr.deleteById(Id);
        return true;
    }

    // ================= UPDATE USER =================
    public boolean update1(Integer Id, User u) {
        return userr.findById(Id).map(existing -> {

            if (u.getName() != null) existing.setName(u.getName());
            if (u.getEmail() != null) existing.setEmail(u.getEmail());
            if (u.getPhone() != null) existing.setPhone(u.getPhone());
            if (u.getRole() != null) existing.setRole(u.getRole());
            if (u.getStatus() != null) existing.setStatus(u.getStatus());

            if (u.getPassword() != null) {
                existing.setPassword(passwordEncoder.encode(u.getPassword()));
            }

            userr.save(existing);
            return true;

        }).orElse(false);
    }

    // ================= LOGIN =================
    public User login(String email, String password) {

        Optional<User> optionalUser = userr.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();

        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }

        return null; // login failed
    }
}