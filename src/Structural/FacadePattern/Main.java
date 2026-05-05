package Structural.FacadePattern;

public class Main {
    public static void main(String[] args) {
        OrderFacade orderFacade = new OrderFacade(
                new InventoryService(),
                new PaymentService(),
                new NotificationService()
        );

        orderFacade.placeOrder("user-1", "product-101", 9997.0);
    }
}