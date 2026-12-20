package orderManager;

public class InvoiceGenerator implements InvoiceService {

    @Override
    public void generateInvoice(Order order, double total) {
        System.out.println("Generating invoice...");
        System.out.println("-------------------------");
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Email: " + order.getCustomerEmail());
        System.out.println("Product: " + order.getProductName());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Final amount: " + total);
        System.out.println("-------------------------");
    }
    
}
