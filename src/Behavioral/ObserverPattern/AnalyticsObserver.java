package Behavioral.ObserverPattern;

public class AnalyticsObserver implements OrderObserver {
    @Override
    public void update(String orderId) {
        System.out.println("Analytics updated for order id: " + orderId);
    }
}
