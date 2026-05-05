package Structural.FacadePattern;

public class OrderFacade {
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;


    public OrderFacade(InventoryService inventoryService, PaymentService paymentService, NotificationService notificationService) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    public void placeOrder(String userId, String productId, double amount) {
        inventoryService.checkStock(productId);
        paymentService.makePayment(amount);
        notificationService.sendConfirmation(userId);
    }


}
