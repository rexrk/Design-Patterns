package Creational.FactoryPattern;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EmailNotificationService implements NotificationService {
    public EmailNotificationService() {
        System.out.println("Email Notification Service Initialized");
    }

    private static final DateTimeFormatter TIMESTAMP_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

    @Override
    public void sendNotification(String message, LocalDateTime timestamp) {
        System.out.println("---------Email Received---------");
        System.out.println("Message   : " + message);
        System.out.println("Timestamp : " + timestamp.format(TIMESTAMP_FORMATTER));
    }

}
