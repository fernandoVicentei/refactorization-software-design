package main.java.orderManager;

public interface InventoryService {
    int getStock(String productName);
    boolean hasStock(String productName, int quantity);
    void reduceStock(String productName, int quantity);
    boolean restoreStock(String productName, int quantity);
}
