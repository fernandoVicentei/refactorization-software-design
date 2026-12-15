package orderManager;

public class TransferPayment implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing bank transfer: " + amount);
    }
}