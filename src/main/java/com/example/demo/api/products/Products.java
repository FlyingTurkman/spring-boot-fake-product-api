package com.example.demo.api.products;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.lib.GetAllProducts;
import com.example.demo.types.Product;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;












@RestController
@RequestMapping("/api/products")
public class Products {
    

    @GetMapping()
    public List<Product> getAllProducts() {
        

        List<Product> allProducts = GetAllProducts.allProducts();

        System.out.println(allProducts);
        return allProducts;
    }


    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id) {
        
        return GetAllProducts.allProducts().stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
    
    
}

