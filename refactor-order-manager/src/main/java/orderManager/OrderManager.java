package orderManager;

public class OrderManager {

    private final InventoryService inventoryService;
    private final OrderValidator orderValidator;
    private final PaymentServiceFactory paymentServiceFactory;
    private final OrderRepository orderRepository;

    public OrderManager(InventoryService inventoryService, OrderValidator orderValidator, PaymentServiceFactory paymentServiceFactory, OrderRepository orderRepository) {
        this.inventoryService = inventoryService;
        this.orderValidator = orderValidator;
        this.paymentServiceFactory = paymentServiceFactory;
        this.orderRepository = orderRepository;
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

        PaymentService paymentService =
        paymentServiceFactory.getPaymentService(order.getPaymentMethod());
        paymentService.processPayment(total);

        this.inventoryService.reduceStock(order.getProductName(), order.getQuantity());

        orderRepository.saveOrder(order);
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
