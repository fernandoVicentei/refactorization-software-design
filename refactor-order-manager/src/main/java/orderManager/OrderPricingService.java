package orderManager;

public class OrderPricingService {

    private static final double PREMIUM_DISCOUNT = 0.10;
    private static final double STANDARD_DISCOUNT = 0.05;
    private static final double DISCOUNT_THRESHOLD = 200.00;
    private static final double FREE_SHIPPING_THRESHOLD = 100.00;
    private static final double SHIPPING_COST = 9.99;

    public OrderPrice calculatePrice(Order order) {

        double subtotal = order.getUnitPrice() * order.getQuantity();
        double discount = 0;

        if (order.isPremiumCustomer()) {
            discount = subtotal * PREMIUM_DISCOUNT;
        } else if (subtotal > DISCOUNT_THRESHOLD) {
            discount = subtotal * STANDARD_DISCOUNT;
        }

        double discountedAmount = subtotal - discount;

        double shippingCost = discountedAmount >= FREE_SHIPPING_THRESHOLD
                ? 0
                : SHIPPING_COST;

        double total = discountedAmount + shippingCost;

        return new OrderPrice(subtotal, discount, shippingCost, total);
    }
}
