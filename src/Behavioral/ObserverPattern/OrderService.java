package Behavioral.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final List<OrderObserver> orderObservers = new ArrayList<>();

    public void addObserver(OrderObserver orderObserver) {
        orderObservers.add(orderObserver);
    }

    public void removeObserver(OrderObserver orderObserver) {
        orderObservers.remove(orderObserver);
    }

    public void placeOrder(String orderId, String itemId, int quantity) {
        System.out.println("Order placed for Item: " + itemId + " Quantity: " + quantity);
        notifyObservers(orderId);
    }

    private void notifyObservers(String orderId) {
        orderObservers.forEach(orderObserver -> orderObserver.update(orderId));
    }
}
