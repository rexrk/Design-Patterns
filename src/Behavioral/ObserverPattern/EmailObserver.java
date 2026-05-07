package Behavioral.ObserverPattern;

public class EmailObserver implements OrderObserver {
    @Override
    public void update(String orderId) {
        System.out.println("Email sent for order id:" + orderId);
    }
}
