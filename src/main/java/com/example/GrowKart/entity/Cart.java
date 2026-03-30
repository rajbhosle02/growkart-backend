package com.example.GrowKart.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;



@Entity
@Table(name = "cart")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cartId;

    
    private Integer quantity = 1;
	




	 @LastModifiedDate
	 private Instant updatedon;
	 
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Override
	public String toString() {
		return "Cart [cartId=" + cartId + ", quantity=" + quantity + ", updatedon=" + updatedon + ", user=" + user
				+ ", createdAt=" + createdAt + ", product=" + product + "]";
	}

	public Cart(int cartId, Integer quantity, Instant updatedon, User user, LocalDateTime createdAt, Product product) {
		super();
		this.cartId = cartId;
		this.quantity = quantity;
		this.updatedon = updatedon;
		this.user = user;
		this.createdAt = createdAt;
		this.product = product;
	}

	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Instant getUpdatedon() {
		return updatedon;
	}

	public void setUpdatedon(Instant updatedon) {
		this.updatedon = updatedon;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	@CreatedDate
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @ManyToOne
	 @JoinColumn(name = "productId")
	 private Product product;

	

    // getters and setters
}
