package orderManager;

public class PaymentServiceFactory {

    public PaymentService getPaymentService(String paymentMethod) {

        if (paymentMethod == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }

        if (paymentMethod.equalsIgnoreCase("PAYPAL")) {
            return new PayPalPayment();
        }

        if (paymentMethod.equalsIgnoreCase("TRANSFER")) {
            return new TransferPayment();
        }

        throw new IllegalArgumentException("Invalid payment method");
    }
}