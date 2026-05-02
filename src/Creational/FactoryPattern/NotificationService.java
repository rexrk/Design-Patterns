package Creational.FactoryPattern;

import java.time.LocalDateTime;

public interface NotificationService {
    void sendNotification(String message, LocalDateTime timestamp);
}