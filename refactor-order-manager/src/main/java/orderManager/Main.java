package orderManager;

public class Main {

    public static void main(String[] args) {
        InventoryService inventoryService = new InMemoryInventoryService();
        OrderValidator orderValidator = new OrderValidator(inventoryService);
        PaymentServiceFactory paymentServiceFactory = new PaymentServiceFactory();
        OrderRepository orderRepository = new InMemoryOrderRepository();
        NotificationService notificationService = new EmailNotificationService();
        InvoiceService invoiceService = new InvoiceGenerator();
        OrderPricingService orderPricingService = new OrderPricingService();

        OrderManager orderManager = new OrderManager(
                inventoryService,
                orderValidator,
                paymentServiceFactory,
                orderRepository,
                notificationService,
                invoiceService,
                orderPricingService
        );
        Order order = new Order(
                "Fernando",
                "fernando@example.com",
                "Laptop",
                2,
                750.00,
                "PAYPAL",
                true
        );
        orderManager.processOrder(order);
    }
}