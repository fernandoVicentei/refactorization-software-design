package orderManager;

public class EmailNotificationService implements NotificationService {

    @Override
    public void sendOrderConfirmation(Order order) {
        System.out.println(
                "Sending confirmation email to " + order.getCustomerEmail()
        );

        System.out.println(
                "Dear " + order.getCustomerName() + ", your order has been confirmed."
        );
    }
    
}
