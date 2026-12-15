package orderManager;

public class PayPalPayment implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment: " + amount);
    }
}