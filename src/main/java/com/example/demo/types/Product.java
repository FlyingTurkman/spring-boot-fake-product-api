package com.example.demo.types;

public class Product {
    

    Integer id;
    String title;
    Float price;
    String description;
    String category;
    String image;
    ProductRating rating;

    public Product(int id, String title, float price, String description, String category, String image, ProductRating rating) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.description = description;
        this.category = category;
        this.image = image;
        this.rating = rating;
    }


    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Float getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getImage() {
        return image;
    }

    public ProductRating getRating() {
        return rating;
    }
    
}
