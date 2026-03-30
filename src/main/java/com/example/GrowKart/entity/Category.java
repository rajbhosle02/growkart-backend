package com.example.GrowKart.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {

    public Category() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Category [categoryId=" + categoryId + ", categoryName=" + categoryName + ", parentCategory="
				+ parentCategory + ", description=" + description + ", isActive=" + isActive + "]";
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public Category getParentCategory() {
		return parentCategory;
	}

	public void setParentCategory(Category parentCategory) {
		this.parentCategory = parentCategory;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int categoryId;

    @Column(nullable = false, unique = true)
    private String categoryName;
    
    @OneToMany(mappedBy = "category")
    private List<Product> products;


    @ManyToOne
    @JoinColumn(name = "parent_category_id")
    private Category parentCategory;

    private String description;

    private boolean isActive = true;

	public Integer getId() {
		// TODO Auto-generated method stub
		return null;
	}

    // getters and setters
}
