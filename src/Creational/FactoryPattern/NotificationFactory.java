package Creational.FactoryPattern;

public class NotificationFactory {
    private NotificationFactory() {
    }

    public static NotificationService getNotificationService(String type){
        if(type.trim().equalsIgnoreCase("email")){
            return new EmailNotificationService();
        }
        else if(type.trim().equalsIgnoreCase("sms")){
            return new SMSNotificationService();
        }
        throw new IllegalArgumentException("Invalid Notification Service");
    }
}
