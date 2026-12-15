package orderManager;

import java.util.HashMap;
import java.util.Map;

public class OrderManager {

    private Map<String, Integer> inventory = new HashMap<>();

    public OrderManager() {
        inventory.put("Laptop", 10);
        inventory.put("Mouse", 50);
        inventory.put("Keyboard", 30);
    }

    public void processOrder(
            String customerName,
            String customerEmail,
            String productName,
            int quantity,
            double unitPrice,
            String paymentMethod,
            boolean premiumCustomer) {

        if (customerName == null || customerName.isEmpty()
                || customerEmail == null || customerEmail.isEmpty()) {
            System.out.println("Invalid customer information");
            return;
        }

        if (productName == null || productName.isEmpty()
                || quantity <= 0 || unitPrice <= 0) {
            System.out.println("Invalid product information");
            return;
        }

        if (!inventory.containsKey(productName)) {
            System.out.println("Product not found");
            return;
        }

        if (inventory.get(productName) < quantity) {
            System.out.println("Insufficient stock");
            return;
        }

        double subtotal = unitPrice * quantity;
        double discount = 0;

        if (premiumCustomer) {
            discount = subtotal * 0.10;
        } else if (subtotal > 200) {
            discount = subtotal * 0.05;
        }

        double total = subtotal - discount;

        if (total >= 100) {
            System.out.println("Free shipping");
        } else {
            total += 9.99;
            System.out.println("Shipping cost: 9.99");
        }

        if (paymentMethod.equalsIgnoreCase("CARD")) {
            System.out.println("Processing card payment...");
        } else if (paymentMethod.equalsIgnoreCase("PAYPAL")) {
            System.out.println("Processing PayPal payment...");
        } else if (paymentMethod.equalsIgnoreCase("TRANSFER")) {
            System.out.println("Processing bank transfer...");
        } else {
            System.out.println("Invalid payment method");
            return;
        }

        inventory.put(productName,
                inventory.get(productName) - quantity);

        System.out.println("Saving order to database...");
        System.out.println("Sending confirmation email to " + customerEmail);
        System.out.println("Generating invoice...");
        System.out.println("Order completed for " + customerName);
        System.out.println("Final amount: " + total);
    }

    public void printInventory() {
        System.out.println("Current inventory:");

        for (String product : inventory.keySet()) {
            System.out.println(
                    product + ": " + inventory.get(product));
        }
    }

    public void printOrderSummary(
            String customerName,
            String productName,
            int quantity,
            double unitPrice) {

        double subtotal = unitPrice * quantity;

        System.out.println("Customer: " + customerName);
        System.out.println("Product: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal: " + subtotal);
    }
}
