package com.ecommerce;

/**
 * Product represents an item available for purchase in the system.
 * It includes properties such as productID, name, and price.
 */
public class Product {
    private int productID;     // ID of the product
    private String name;       // Name of the product
    private double price;      // Price of the product

    public Product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Additional methods (e.g., toString, discount calculations) can be added as needed
}





