
import com.ecommerce.Customer;
import com.ecommerce.Product;
import com.ecommerce.orders.Order;

import java.util.ArrayList;
import java.util.List;

/**
 * Main class:
 * 1. Creates Product instances.
 * 2. Creates a Customer and adds products to the shopping cart.
 * 3. Calculates the cart total.
 * 4. Creates an Order.
 * 5. Displays the order summary and updates the order status.
 */
public class Main {
    public static void main(String[] args) {
        // 1) Create some products
        Product product1 = new Product(101, "Sneakers", 79.99);
        Product product2 = new Product(102, "Jeans", 59.99);
        Product product3 = new Product(103, "T-Shirt", 19.99);

        // 2) Create a customer and add products to their cart
        Customer customer = new Customer(1, "John Do");
        customer.addToCart(product1);
        customer.addToCart(product2);
        customer.addToCart(product3);

        // 3) Calculate the total in the customer's cart
        double cartTotal = customer.calculateTotal();
        System.out.println("Customer " + customer.getName() + "'s cart total: $" + cartTotal);

        // 4) Create an order using the customer's cart items
        List<Product> orderProducts = new ArrayList<>(customer.getCart());
        Order order = new Order(1001, customer, orderProducts);

        // 5) Display order info and update order status
        order.generateOrderSummary();
        order.updateOrderStatus("Paid");
        System.out.println("Updated Order Status: " + order.getStatus());
    }
}
