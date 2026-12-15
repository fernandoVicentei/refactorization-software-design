package orderManager;

public class OrderValidator {
    private final InventoryService inventoryService;
    public OrderValidator(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public boolean validate(Order order) {
        if (order.getCustomerName() == null || order.getCustomerName().isEmpty()
                || order.getCustomerEmail() == null || order.getCustomerEmail().isEmpty()) {
            System.out.println("Invalid customer information");
            return false;
        }

        if (order.getProductName() == null || order.getProductName().isEmpty()
                || order.getQuantity() <= 0 || order.getUnitPrice() <= 0) {
            System.out.println("Invalid product information");
            return false;
        }

        if (!this.inventoryService.hasStock(order.getProductName(), order.getQuantity())) {
            System.out.println("Insufficient stock");
            return false;
        }

        return true;
    }
}
