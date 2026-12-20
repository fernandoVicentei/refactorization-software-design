package orderManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderManagerTest {

    @Mock
    private InventoryService inventoryService;

    @Mock
    private OrderValidator orderValidator;

    @Mock
    private PaymentServiceFactory paymentServiceFactory;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private InvoiceService invoiceService;

    @Mock
    private OrderPricingService orderPricingService;

    @Mock
    private PaymentService paymentService;

    @Mock
    private OrderPrice orderPrice;

    @InjectMocks
    private OrderManager orderManager;

    private Order order;

    @BeforeEach
    void setUp() {
        order = new Order(
                "Fernando",
                "fernando@example.com",
                "Laptop",
                2,
                100.0,
                "PAYPAL",
                false
        );

        when(orderValidator.validate(order)).thenReturn(true);

        when(orderPricingService.calculatePrice(order))
                .thenReturn(orderPrice);

        when(orderPrice.getTotal()).thenReturn(150.0);

        when(paymentServiceFactory.getPaymentService("PAYPAL"))
                .thenReturn(paymentService);
    }

    @Test
    void shouldProcessOrderSuccessfully() {

        PaymentResult paymentResult = new PaymentResult(
                true,
                "Payment approved",
                "paypal_123"
        );

        when(paymentService.processPayment(150.0))
                .thenReturn(paymentResult);

        orderManager.processOrder(order);

        verify(paymentService).processPayment(150.0);

        verify(inventoryService).reduceStock("Laptop", 2);

        verify(orderRepository).saveOrder(order);

        verify(notificationService).sendOrderConfirmation(order);

        verify(invoiceService).generateInvoice(order, 150.0);

        verify(inventoryService, never())
                .restoreStock(anyString(), anyInt());

        verify(paymentService, never())
                .refundPayment(anyString());
    }

    @Test
    void shouldStopProcessingWhenPaymentFails() {

        PaymentResult paymentResult = new PaymentResult(
                false,
                "Payment rejected",
                "paypal_456"
        );

        when(paymentService.processPayment(150.0))
                .thenReturn(paymentResult);

        orderManager.processOrder(order);

        verify(paymentService).processPayment(150.0);

        verifyNoInteractions(
                inventoryService,
                orderRepository,
                notificationService,
                invoiceService
        );

        verify(paymentService, never())
                .refundPayment(anyString());
    }

    @Test
    void shouldRestoreInventoryAndRefundPaymentWhenSavingFails() {

        PaymentResult paymentResult = new PaymentResult(
                true,
                "Payment approved",
                "paypal_789"
        );

        when(paymentService.processPayment(150.0))
                .thenReturn(paymentResult);

        when(inventoryService.restoreStock("Laptop", 2))
                .thenReturn(true);

        doThrow(new OrderPersistenceException("Database connection failed"))
                .when(orderRepository)
                .saveOrder(order);

        assertThrows(
                OrderPersistenceException.class,
                () -> orderManager.processOrder(order)
        );

        verify(paymentService).processPayment(150.0);

        verify(inventoryService).reduceStock("Laptop", 2);

        verify(orderRepository).saveOrder(order);

        verify(inventoryService).restoreStock("Laptop", 2);

        verify(paymentService).refundPayment("paypal_789");

        verifyNoInteractions(notificationService, invoiceService);
    }
}