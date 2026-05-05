package Structural.FacadePattern;

public class OrderService {
}

class InventoryService {
    public void checkStock(String productId) {
        System.out.println("Stock checked for " + productId);
    }
}

class PaymentService {
    public void makePayment(double amount) {
        System.out.println("Payment done: " + amount);
    }
}

class NotificationService {
    public void sendConfirmation(String userId) {
        System.out.println("Confirmation sent to " + userId);
    }
}