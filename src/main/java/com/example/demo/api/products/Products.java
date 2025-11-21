package com.example.demo.api.products;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.lib.GetAllProducts;
import com.example.demo.types.Product;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;













@RestController
@RequestMapping("/api/products")
public class Products {
    

    @GetMapping()
    public List<Product> getAllProducts() {
        

        List<Product> allProducts = GetAllProducts.allProducts();

        return allProducts;
    }

    private static class ProductsPostBody {
        String title;
        String category;

        public String getTitle() {
            return title;
        }

        public String getCategory() {
            return category;
        }
    }
    @PostMapping()
    public List<Product> postMethodName(@RequestBody ProductsPostBody entity) {
        
        String title = entity.getTitle();
        String category = entity.getCategory();

        List<Product> allProducts = GetAllProducts.allProducts();

        List<Product> filteredByTitle = allProducts;

        if (title != null) {
            filteredByTitle = filteredByTitle.stream().filter(p -> p.getTitle().toLowerCase().contains(title.toLowerCase()) || p.getDescription().toLowerCase().contains(title.toLowerCase())).toList();
        }
        
        List<Product> filteredByCategory = filteredByTitle;

        if (category != null) {
            filteredByCategory = filteredByCategory.stream().filter(p -> p.getCategory().toLowerCase() == category.toLowerCase()).toList();
        }

        List <Product> filteredProducts = filteredByCategory;

        return filteredProducts;
    }
    


    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id) {
        
        return GetAllProducts.allProducts().stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
    
    
}

