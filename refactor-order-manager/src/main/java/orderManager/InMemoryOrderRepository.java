package orderManager;

import java.util.ArrayList;
import java.util.List;

public class InMemoryOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    
    @Override
    public void saveOrder(Order order) {
        
        try {
            orders.add(order);
            System.out.println("Saving order to database...");
        } catch (Exception e) {
            throw new OrderPersistenceException("Failed to save order: " + order, e);
        }
        
    }
    
}
