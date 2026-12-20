# Practice 02 – Order Management System

## Overview

This project focuses on refactoring an Order Management System using Clean Code principles and software design best practices.

The objective was to transform an initial implementation that concentrated multiple responsibilities within a single class, improving its structure, readability, maintainability, and separation of concerns.

## Original Code (Before Refactoring)

The initial implementation concentrated order validation, inventory management, price calculation, payment processing, and other operations within a single `OrderManager` class.

```java
package orderManagement;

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
```

## Refactoring Performed

The initial implementation was reorganized into separate classes and services, assigning specific responsibilities to each component.

### Main Responsibilities

- **OrderManager:** coordinates order processing and interactions between services.
- **OrderValidator:** validates order information.
- **OrderPricingService:** calculates prices, discounts, and shipping costs.
- **InventoryService:** manages inventory operations.
- **PaymentService:** processes payments and refund requests.
- **PaymentResult:** represents the result of a payment operation.
- **OrderRepository:** handles order persistence.
- **NotificationService:** manages customer notifications.
- **InvoiceService:** handles invoice generation.

## Main Features

- Order validation and processing.
- Price calculation, discounts, and shipping costs.
- Inventory management.
- Payment processing and refunds.
- Order persistence.
- Customer notifications and invoice generation.
- Error handling and compensating actions when an operation fails.

## Concepts Applied

- **Clean Code:** meaningful names, readable methods, and reduced complexity.
- **SOLID:** especially SRP and DIP.
- **Dependency Injection:** constructor-based dependency injection.
- **Separation of Concerns:** independent services for each operation.
- **Exception Handling:** custom exceptions and error propagation.
- **Error Recovery:** inventory restoration and payment refunds when persistence fails.
- **Unit Testing:** validating business logic and service interactions using JUnit and Mockito.

## Testing

Unit tests were implemented to validate the main order-processing scenarios:

- Successful order processing.
- Payment rejection.
- Persistence failure and compensating actions, including inventory restoration and payment refunds.

Mockito was used to simulate dependencies and verify service interactions.

## Technologies

- Java 25
- Maven
- JUnit 5
- Mockito
- Git & GitHub

## Execution

Run the unit tests using:

```bash
mvn clean test
```