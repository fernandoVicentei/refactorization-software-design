package orderManager;

public class Order {
    private String customerName;
    private String customerEmail;
    private String productName;
    private int quantity;
    private double unitPrice;
    private String paymentMethod;
    private boolean premiumCustomer;

    public Order(String customerName, String customerEmail, String productName, int quantity, double unitPrice, String paymentMethod, boolean premiumCustomer) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.paymentMethod = paymentMethod;
        this.premiumCustomer = premiumCustomer;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public boolean isPremiumCustomer() {
        return premiumCustomer;
    }
}
