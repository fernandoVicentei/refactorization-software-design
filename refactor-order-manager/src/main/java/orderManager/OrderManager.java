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
        PaymentResult paymentResult = paymentService.processPayment(orderPrice.getTotal());

        if (!paymentResult.isSuccess()) {
            System.out.println("Payment failed for order: " + paymentResult.getTransactionId());
            return;
        }

        String transactionId = paymentResult.getTransactionId();

        this.inventoryService.reduceStock(order.getProductName(), order.getQuantity());

        try {
            orderRepository.saveOrder(order);
        } catch (OrderPersistenceException e) {
            System.out.println("Order persistence failed: " + e.getMessage());
            boolean inventoryRestored = this.inventoryService.restoreStock(
                    order.getProductName(),
                    order.getQuantity()
            );
            if (!inventoryRestored) {
                System.out.println("WARNING: Inventory restoration failed.");
            }
            boolean paymentRefunded = paymentService.refundPayment(transactionId);
            if (!paymentRefunded) {
                System.out.println("WARNING: Payment refund failed. Manual intervention required.");
            }
            throw e;
        }

        notificationService.sendOrderConfirmation(order);
        invoiceService.generateInvoice(order, orderPrice.getTotal());


        System.out.println("Order completed for " + order.getCustomerName());
        System.out.println("Final amount: " + orderPrice.getTotal());

    }
}
