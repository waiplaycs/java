package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;

import java.util.List;

/**
 * Order represents a purchase order placed by a customer.
 * It includes properties such as orderID, customer, product list, and order total.
 * It also provides methods to generate summaries, update status, etc.
 */
public class Order {
    private int orderID;             // Order ID
    private Customer customer;       // Customer who placed the order
    private List<Product> products;  // List of products in the order
    private double orderTotal;       // Total cost of the order
    private String status;           // Order status (e.g., "Created", "Paid", "Shipped", "Completed")

    public Order(int orderID, Customer customer, List<Product> products) {
        this.orderID = orderID;
        this.customer = customer;
        this.products = products;
        this.orderTotal = calculateOrderTotal();
        this.status = "Created";
    }

    /**
     * Calculate the total cost of all products in the order.
     */
    private double calculateOrderTotal() {
        double total = 0.0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    /**
     * Generate a summary of the order (e.g., to display or print).
     */
    public void generateOrderSummary() {
        System.out.println("===== Order Summary =====");
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Products:");
        for (Product p : products) {
            System.out.println(" - " + p.getName() + " (Price: " + p.getPrice() + ")");
        }
        System.out.println("Order Total: " + orderTotal);
        System.out.println("Order Status: " + status);
        System.out.println("=========================");
    }

    /**
     * Update the status of the order.
     */
    public void updateOrderStatus(String newStatus) {
        this.status = newStatus;
    }

    // Getters and Setters
    public int getOrderID() {
        return orderID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getOrderTotal() {
        return orderTotal;
    }

    public String getStatus() {
        return status;
    }
}

