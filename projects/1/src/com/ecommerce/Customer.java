package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer represents a user with attributes such as customerID, name,
 * and a shopping cart (a list of products).
 * It provides methods to add/remove products to/from the cart,
 * and to calculate the cart's total cost.
 */
public class Customer {
    private int customerID;         // ID of the customer
    private String name;            // Name of the customer
    private List<Product> cart;     // Shopping cart containing products

    public Customer(int customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.cart = new ArrayList<>();
    }

    /**
     * Add a product to the cart.
     */
    public void addToCart(Product product) {
        cart.add(product);
    }

    /**
     * Remove a product from the cart.
     */
    public void removeFromCart(Product product) {
        cart.remove(product);
    }

    /**
     * Calculate the total price of all products in the cart.
     */
    public double calculateTotal() {
        double total = 0.0;
        for (Product product : cart) {
            total += product.getPrice();
        }
        return total;
    }

    // Getters and Setters
    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public List<Product> getCart() {
        return cart;
    }

}
