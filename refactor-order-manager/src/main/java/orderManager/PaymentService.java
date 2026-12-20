package orderManager;

public interface PaymentService {
    PaymentResult processPayment(double amount);

    boolean refundPayment(String transactionId);
}