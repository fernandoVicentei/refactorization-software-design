package orderManager;

public class OrderManager {

    private final InventoryService inventoryService;
    private final OrderValidator orderValidator;

    public OrderManager(InventoryService inventoryService, OrderValidator orderValidator) {
        this.inventoryService = inventoryService;
        this.orderValidator = orderValidator;
    }

    public void processOrder(Order order) {

        if (!this.orderValidator.validate(order)) {
            return;
        }

        double subtotal = order.getUnitPrice() * order.getQuantity();
        double discount = 0;

        if (order.isPremiumCustomer()) {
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

        if (order.getPaymentMethod().equalsIgnoreCase("CARD")) {
            System.out.println("Processing card payment...");
        } else if (order.getPaymentMethod().equalsIgnoreCase("PAYPAL")) {
            System.out.println("Processing PayPal payment...");
        } else if (order.getPaymentMethod().equalsIgnoreCase("TRANSFER")) {
            System.out.println("Processing bank transfer...");
        } else {
            System.out.println("Invalid payment method");
            return;
        }

        this.inventoryService.reduceStock(order.getProductName(), order.getQuantity());

        System.out.println("Saving order to database...");
        System.out.println("Sending confirmation email to " + order.getCustomerEmail());
        System.out.println("Generating invoice...");
        System.out.println("Order completed for " + order.getCustomerName());
        System.out.println("Final amount: " + total);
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
