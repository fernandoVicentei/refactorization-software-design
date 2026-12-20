package orderManager;

public class TransferPayment implements PaymentService {

    @Override
    public PaymentResult processPayment(double amount) {
        System.out.println("Processing bank transfer: " + amount);
        return new PaymentResult(true, "Bank transfer processed successfully", "transfer_" + System.currentTimeMillis());
    }

    @Override
    public boolean refundPayment(String transactionId) {
        System.out.println("Refunding bank transfer with transaction ID: " + transactionId);
        return true;
    }
}