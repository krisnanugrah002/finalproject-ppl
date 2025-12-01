package com.example.campusthrift.model;

import java.io.Serializable;

public class Product implements Serializable {
    private String id;
    private String name;
    private String description;
    private double price;
    private int stock;
    private String sellerId;
    private int imageResId; // Placeholder gambar (int drawable)
    private ProductStatus status;

    public enum ProductStatus {
        PUBLISHED,      // Lolos sensor
        UNDER_REVIEW,   // Kena filter
        REJECTED
    }

    public Product(String id, String name, String description, double price, int stock, String sellerId, int imageResId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.sellerId = sellerId;
        this.imageResId = imageResId;
        this.status = ProductStatus.PUBLISHED; // Default
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getSellerId() { return sellerId; }
    public int getImageResId() { return imageResId; }

    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }
}