package com.example.GrowKart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.GrowKart.entity.Product;
import com.example.GrowKart.service.ProductService;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService products;

    @GetMapping("/get/{id}")
    public Product getbyid(@PathVariable Integer id) {
        return products.getbyid(id);
    }
    @GetMapping("/getall")
    public List<Product> getall() {
        List<Product> list = products.getall();
        System.out.println("PRODUCT COUNT = " + list.size());
        return list;
    }


    
    @PostMapping("/add1")
    public Product add1(@RequestBody Product p) {
        return products.add1(p);
    }
    
    
    @DeleteMapping("/delete/{id}")
    public String delete1( @PathVariable Integer id)
    {
    	  return products.delete1(id);
    }
     
    
    @PatchMapping("/update/{Id}")
    public ResponseEntity<String> update(@PathVariable Integer Id, @RequestBody Product p)
    {
        boolean updated = products.update(Id, p);
        if (updated) return ResponseEntity.ok("product updated successfully");
        else return ResponseEntity.status(404).body("product not found");
    }
    	
    @GetMapping("/category/{id}")
    public List<Product> getByCategory(@PathVariable int id) {
        return products.getProductsByCategory(id);
    }

    

}
