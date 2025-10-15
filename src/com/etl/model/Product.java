package com.etl.model;

public class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stock;

    public Product(int productId, String productName, String category, double price, int stock) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // Getters
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-30s %-15s %-10.2f %-5d",
                productId, productName, category, price, stock);
    }
}
