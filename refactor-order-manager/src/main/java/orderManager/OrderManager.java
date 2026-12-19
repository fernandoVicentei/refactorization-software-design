package orderManager;

public class OrderManager {

    private final InventoryService inventoryService;
    private final OrderValidator orderValidator;
    private final PaymentServiceFactory paymentServiceFactory;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    private final InvoiceService invoiceService;
    private final OrderPricingService orderPricingService;

    public OrderManager(InventoryService inventoryService, OrderValidator orderValidator, PaymentServiceFactory paymentServiceFactory, OrderRepository orderRepository, NotificationService notificationService, InvoiceService invoiceService, OrderPricingService orderPricingService) {
        this.inventoryService = inventoryService;
        this.orderValidator = orderValidator;
        this.paymentServiceFactory = paymentServiceFactory;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
        this.invoiceService = invoiceService;
        this.orderPricingService = orderPricingService;
    }

    public void processOrder(Order order) {

        if (!this.orderValidator.validate(order)) {
            return;
        }

        OrderPrice orderPrice = this.orderPricingService.calculatePrice(order);
        PaymentService paymentService = this.paymentServiceFactory.getPaymentService(order.getPaymentMethod());
        paymentService.processPayment(orderPrice.getTotal());

        this.inventoryService.reduceStock(order.getProductName(), order.getQuantity());

        orderRepository.saveOrder(order);
        notificationService.sendOrderConfirmation(order);
        invoiceService.generateInvoice(order, orderPrice.getTotal());


        System.out.println("Order completed for " + order.getCustomerName());
        System.out.println("Final amount: " + orderPrice.getTotal());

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
