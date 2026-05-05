package Behavioral.StrategyPattern;

public class App {
    public static void main(String[] args) {
        PaymentStrategy card = new CardPayment();
        PaymentStrategy upi = new UpiPayment();


        PaymentService service = new PaymentService(card);
        service.processPayment(500);


        service = new PaymentService(upi);
        service.processPayment(1000);

    }
}
