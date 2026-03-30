package com.example.GrowKart.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.GrowKart.entity.*;
import com.example.GrowKart.repository.UserRepo;
import com.example.GrowKart.service.Emailservice;
import com.example.GrowKart.service.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

	@Autowired
	private UserService users;
	
	@Autowired
	private UserRepo userr;
	
	@Autowired
	private Emailservice emails;
	
	 @Autowired
	    private PasswordEncoder passwordEncoder;
	 
	@GetMapping("/get/{Id}")
	public User get1(@PathVariable Integer Id) {
		return users.get1(Id);
	}
	
	@GetMapping("/getall")
	public List<User> getalluser(){
		return users.getalluser();
	}
	
	@PostMapping("/add")
	public void add1( @RequestBody User u) {
		u.setStatus(UserStatus.ACTIVE);    // default status
	    u.setCreatedAt(LocalDateTime.now());
		 users.add1(u);
	}
	

	@DeleteMapping("delete/{Id}")
	public ResponseEntity<String> delete1(@PathVariable Integer Id)
	{
		boolean deleted = users.delete1(Id);
		
		if(deleted) {
			return ResponseEntity.ok(" User deleted successfully ");
		}
		else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" User not found");
		}
		
	}
	
	@PatchMapping("/update/{Id}")
	public ResponseEntity<String> update1(@PathVariable Integer Id  ,@RequestBody User u)
	{
	
		boolean updated = users.update1(Id,u);
		
		if(updated) {
		    return ResponseEntity.ok(" User updated successfully");
		}
		else {
			return ResponseEntity.status(404).body(" user not  found");
		}
	}
	
	
	@PostMapping("/login")
	
	public ResponseEntity<?> login(@RequestBody Map<String, String> data) {

	    String email = data.get("email");
	    String password = data.get("password");

	    User user = users.login(email, password);

	    if (user == null) {
	        return ResponseEntity
	                .status(HttpStatus.UNAUTHORIZED)
	                .body("Invalid email or password");
	    }

	    return ResponseEntity.ok(user);
	}
	
	@PostMapping("/sendOtp")
	public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> request) {
	    String email = request.get("email");

	    // 1. Check if user exists
	    Optional<User> userOpt = userr.findByEmail(email);
	    if (userOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("Email not registered");
	    }

	    // 2. Generate OTP
	    String otp = String.valueOf((int)(Math.random() * 900000) + 100000); // 6-digit OTP

	    // 3. Save OTP (example: in DB or in-memory cache)
	    userOpt.get().setOtp(otp);
	    userOpt.get().setOtpExpiry(LocalDateTime.now().plusMinutes(5));
	    userr.save(userOpt.get());

	    // 4. Send OTP via email (use your email service)
	    emails.sendOtp(email, otp);

	    return ResponseEntity.ok(Map.of("message", "OTP sent to your email"));
	}

	@PostMapping("/reset-password")
	public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
	    String email = request.get("email");
	    String otp = request.get("otp");
	    String newPassword = request.get("newPassword");

	    Optional<User> userOpt = userr.findByEmail(email);
	    if (userOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("Email not registered");
	    }

	    User user = userOpt.get();

	   
	    if (!otp.equals(user.getOtp()) || user.getOtpExpiry().isBefore(LocalDateTime.now())) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body("Invalid or expired OTP");
	    }

	  
	    String encodedPassword = passwordEncoder.encode(newPassword);
	    user.setPassword(encodedPassword);

	   
	    user.setOtp(null);
	    user.setOtpExpiry(null);

	    userr.save(user);

	    return ResponseEntity.ok(Map.of("message", "Password reset successfully ✅"));
	}

}
