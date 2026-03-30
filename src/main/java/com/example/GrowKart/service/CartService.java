package com.example.GrowKart.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.entity.Cart;
import com.example.GrowKart.entity.Product;
import com.example.GrowKart.entity.User;
import com.example.GrowKart.repository.CartRepo;
import com.example.GrowKart.repository.ProductRepo;
import com.example.GrowKart.repository.UserRepo;


@Service
public class CartService {

	@Autowired
private CartRepo cartr;

@Autowired
private UserRepo userr;

@Autowired
private ProductRepo productr;


public List<Cart> getall() {
	// TODO Auto-generated method stub
	return cartr.findAll();
}

public Cart add1(int userId, int productId, Integer quantity) {
	// TODO Auto-generated method stub
	
	User user = userr.findById(userId).orElseThrow(()-> new RuntimeException(" user not found "));
	   
	   Product product = productr.findById(productId).orElseThrow(()-> new RuntimeException(" product not found"));
	   
	   Cart existingitem = cartr.findByUserAndProduct(user,product);
	   
	   if(existingitem !=null) {
		   
		   existingitem.setQuantity(existingitem.getQuantity()+ quantity); 
		   return cartr.save(existingitem);
	   }
	   
	   else {
	   Cart newcartitem = new Cart();
	   newcartitem.setUser(user);
	   newcartitem.setProduct(product);
	   newcartitem.setQuantity(quantity);;
	   
	   return cartr.save(newcartitem);
	   
	   }
	
}




public List<Cart> getCartByUser(int userId) {
    return cartr.findByUserUserId(userId);
}


public Cart getbyid(int cartId) {
	// TODO Auto-generated method stub
	return cartr.findById(cartId).orElse(null);
}

public Optional<User> getCartByUserId(int userId) {
	// TODO Auto-generated method stub
	return userr.findById(userId);
}

public Cart updatecart(int cartId, Cart cart) {
	// TODO Auto-generated method stub
	Cart existing = cartr.findById(cartId).orElseThrow(()-> new RuntimeException("Cart not found"));
	   
	   existing.setQuantity(cart.getQuantity());
	   existing.setProduct(cart.getProduct());
	   existing.setUser(cart.getUser());
	return  cartr.save(existing);
}
public void delete1(int cartId) {

    if (!cartr.existsById(cartId)) {
        throw new RuntimeException("Cart item not found");
    }

    cartr.deleteById(cartId);
}

public Cart addSingle(User user, Product product, Integer quantity) {

    // check if product already exists in cart
    Cart existingCart = cartr.findByUserAndProduct(user, product);

    if (existingCart != null) {
        existingCart.setQuantity(existingCart.getQuantity() + quantity);
        return cartr.save(existingCart);
    }

    // else create new cart entry
    Cart cart = new Cart();
    cart.setUser(user);
    cart.setProduct(product);
    cart.setQuantity(quantity);

    return cartr.save(cart);
}

public void addsingle(int cartId, Product product, Integer quantity) {
	// TODO Auto-generated method stub
	
}



//public void addsingle(int cartId, Product product, Integer quantity) {
//	// TODO Auto-generated method stub
//	
//}


}
