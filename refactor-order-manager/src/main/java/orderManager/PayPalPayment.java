package orderManager;

public class PayPalPayment implements PaymentService {

    @Override
    public PaymentResult processPayment(double amount) {
        System.out.println("Processing PayPal payment: " + amount);
        return new PaymentResult(true, "PayPal payment processed successfully", "paypal_" + System.currentTimeMillis());
    }

    @Override
    public boolean refundPayment(String transactionId) {
        System.out.println("Refunding PayPal payment with transaction ID: " + transactionId);
        return true;
    }
}