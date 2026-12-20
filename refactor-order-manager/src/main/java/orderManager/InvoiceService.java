package orderManager;

public interface InvoiceService {
    void generateInvoice(Order order, double total);
}
