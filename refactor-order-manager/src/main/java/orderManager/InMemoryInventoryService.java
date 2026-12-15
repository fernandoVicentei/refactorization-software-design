package main.java.orderManager;

import java.util.HashMap;
import java.util.Map;

public class InMemoryInventoryService implements InventoryService {
    private Map<String, Integer> inventory = new HashMap<>();

    public InMemoryInventoryService() {
        inventory.put("Laptop", 10);
        inventory.put("Mouse", 50);
        inventory.put("Keyboard", 30);
    }

    @Override
    public int getStock(String productName) {
        return inventory.getOrDefault(productName, 0);
    }

    @Override
    public boolean hasStock(String productName, int quantity) {
        return getStock(productName) >= quantity;
    }

    @Override
    public void reduceStock(String productName, int quantity) {
        if(hasStock(productName, quantity)) {
            inventory.put(productName, getStock(productName) - quantity);
        }else {
            throw new IllegalArgumentException("Insufficient stock for product: " + productName);
        }
    }

    @Override
    public boolean restoreStock(String productName, int quantity) {
        if (inventory.containsKey(productName) && quantity > 0) {
            inventory.put(productName, getStock(productName) + quantity);
            return true;
        }
        return false;
    }
}
