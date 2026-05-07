package Behavioral.ObserverPattern;

public class App {
    public static void main(String[] args) {
        OrderObserver emailObserver = new EmailObserver();
        OrderObserver analyticsObserver = new AnalyticsObserver();

        OrderService orderService = new OrderService();
        orderService.addObserver(emailObserver);
        orderService.addObserver(analyticsObserver);

        orderService.placeOrder("Ord01", "Itm03", 2);
    }
}
