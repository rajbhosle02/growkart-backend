package com.example.GrowKart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.GrowKart.entity.Category;
import com.example.GrowKart.entity.Product;
import com.example.GrowKart.repository.CategoryRepo;
import com.example.GrowKart.repository.ProductRepo;

@Service
public class ProductService {
@Autowired 
private ProductRepo productr;

public Product getbyid(Integer id) {
	// TODO Auto-generated method stub
	return productr.findById(id).orElse(null);
}

public List<Product> getall() {
	// TODO Auto-generated method stub
	return productr.findAll();
}

public Product add1(Product p) {
	// TODO Auto-generated method stub
	return productr.save(p);
}

public String delete1(Integer id) {
    productr.deleteById(id);
    return "Product deleted successfully";
}

public boolean update(Integer Id, Product p) {
    return productr.findById(Id).map(existing -> {

        if (p.getProductName() != null)
            existing.setProductName(p.getProductName());

        if (p.getCategory() != null)
            existing.setCategory(p.getCategory());

        if (p.getPrice() > 0)
            existing.setPrice(p.getPrice());

        if (p.getDiscountPrice() > 0)
            existing.setDiscountPrice(p.getDiscountPrice());

        if (p.getImageUrl() != null)
            existing.setImageUrl(p.getImageUrl());

        if (p.getDescription() != null)
            existing.setDescription(p.getDescription());

        if (p.getStockQuantity() >= 0)
            existing.setStockQuantity(p.getStockQuantity());

        if (p.getSku() != null)
            existing.setSku(p.getSku());

        if (p.getRating() > 0)
            existing.setRating(p.getRating());

        existing.setActive(p.isActive()); // boolean always updates

        productr.save(existing);
        return true;

    }).orElse(false);
}

public List<Product> getProductsByCategory(int categoryId) {
    return productr.findByCategoryCategoryId(categoryId);
}


}
