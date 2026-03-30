package com.example.GrowKart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "products")

public class Product {

    @Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", category=" + category
				+ ", price=" + price + ", discountPrice=" + discountPrice + ", imageUrl=" + imageUrl + ", description="
				+ description + ", stockQuantity=" + stockQuantity + ", sku=" + sku + ", rating=" + rating
				+ ", isActive=" + isActive + ", createdAt=" + createdAt + "]";
	}

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getDiscountPrice() {
		return discountPrice;
	}

	public void setDiscountPrice(double discountPrice) {
		this.discountPrice = discountPrice;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;
	
    @NotBlank
    private String productName;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    
    @NotNull
    private double price;
    
    private double discountPrice;
    
    @Column(nullable = false)
    private String imageUrl;
   
    @Column(length = 1000)
    private String description;

    private int stockQuantity;
    
    private String sku;
    
    private double rating;

    public Product(int productId, String productName, Category category, double price, double discountPrice,
			String imageUrl, String description, int stockQuantity, String sku, double rating, boolean isActive,
			LocalDateTime createdAt) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.discountPrice = discountPrice;
		this.imageUrl = imageUrl;
		this.description = description;
		this.stockQuantity = stockQuantity;
		this.sku = sku;
		this.rating = rating;
		this.isActive = isActive;
		this.createdAt = createdAt;
	}

	private boolean isActive = true;

    private LocalDateTime createdAt = LocalDateTime.now();



    // getters and setters
}
