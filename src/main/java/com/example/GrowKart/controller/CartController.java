package com.example.GrowKart.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.GrowKart.entity.Cart;
import com.example.GrowKart.entity.User;
import com.example.GrowKart.repository.CartRepo;
import com.example.GrowKart.service.CartService;


@RestController
@RequestMapping("/cart")
@CrossOrigin("*")
public class CartController {

	@Autowired
	private CartService carts;
	
	@Autowired
	private CartRepo cartr;
	
	// getall
	
	@GetMapping("/getall")
	public List <Cart> getall(){
		return carts.getall();
	}
	
	// add 1 
	
	@PostMapping("/add")
	public String add1(@RequestParam int userId , @RequestParam (defaultValue = "1") Integer Quantity ,  int productId){
		// TODO Auto-generated method stub
		carts.add1(userId , productId , Quantity);
		return "item added successfully";
	}
	
	
//	@PostMapping("/add1")
//	public String addsingle(@RequestBody Cart request) {
//	    carts.addsingle(
//	        request.getCartId(),
//	        request.getProduct(),
//	        request.getQuantity()
//	    );
//	    return "item added successfully";
//	}

	
	@GetMapping("/get/{id}")
	public Cart getbyid(@PathVariable int id) {
		return carts.getbyid(id);
	}
	
	@GetMapping ("/user/{userId}")
	public Optional<User> getCartByUserId(@PathVariable int userId){
		return carts.getCartByUserId(userId);
	}
	
	@PutMapping("/update/{id}")
	public Cart updatecart(@PathVariable int id , @RequestBody  Cart cart) {
		return carts.updatecart(id , cart);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete1(@PathVariable int id) {
	    carts.delete1(id);
	    return ResponseEntity.ok("Cart item deleted successfully");
	}
	
	@GetMapping("/getall1")
	public List<Cart> getCartByUser(@RequestParam int userId) {
	    return carts.getCartByUser(userId);
	}
	
	@PutMapping("/update")
	public Cart updateQuantity(
	        @RequestParam Integer cartId,
	        @RequestParam Integer quantity) {

	    Cart cart = cartr.findById(cartId)
	            .orElseThrow(() -> new RuntimeException("Cart not found"));

	    cart.setQuantity(quantity);
	    return cartr.save(cart);
	}


}
