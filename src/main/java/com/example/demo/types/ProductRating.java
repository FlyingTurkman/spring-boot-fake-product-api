package com.example.demo.types;

public class ProductRating {
    
    Float rate;
    Integer count;

    public ProductRating(Float rate, Integer count) {
        this.rate = rate;
        this.count = count;
    }

    public Float getRate() {
        return rate;
    }

    public Integer getCount() {
        return count;
    }
}
