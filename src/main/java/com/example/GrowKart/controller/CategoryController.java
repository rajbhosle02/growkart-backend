package com.example.GrowKart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.GrowKart.entity.Category;
import com.example.GrowKart.entity.Product;
import com.example.GrowKart.repository.CategoryRepo;
import com.example.GrowKart.repository.ProductRepo;
import com.example.GrowKart.service.CategoryService;

@RestController
@RequestMapping("/category")
@CrossOrigin("*")
public class CategoryController {

	@Autowired
	private CategoryService categorys;
	
	@Autowired
    private CategoryRepo categoryr;

	@Autowired
	private ProductRepo productr;
    @GetMapping("/getall")
    public List<Category> getAllCategories() {
        return categoryr.findAll();
    }
    
    @GetMapping("/{id}")
    public List<Product> getByCategory(@PathVariable int id) {
        return productr.findByCategoryCategoryId(id);
    }

}
