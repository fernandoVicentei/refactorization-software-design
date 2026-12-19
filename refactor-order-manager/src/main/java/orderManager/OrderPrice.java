package orderManager;

public class OrderPrice {

    private final double subtotal;
    private final double discount;
    private final double shippingCost;
    private final double total;

    public OrderPrice(double subtotal, double discount, double shippingCost, double total) {
        this.subtotal = subtotal;
        this.discount = discount;
        this.shippingCost = shippingCost;
        this.total = total;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getShippingCost() {
        return shippingCost;
    }

    public double getTotal() {
        return total;
    }
}