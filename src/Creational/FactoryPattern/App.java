package Creational.FactoryPattern;

import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {
        NotificationService notificationService = NotificationFactory.getNotificationService("email");
        notificationService.sendNotification("hello baka", LocalDateTime.now());



        NotificationService notificationService2 = NotificationFactory.getNotificationService("sms");
        notificationService2.sendNotification("hello sms", LocalDateTime.now());
    }
}
