package org.example;

public class NotificationService {
    private final INotificationSender sender;

    public NotificationService(INotificationSender sender) {
        this.sender = sender;
    }

    public void notify(String recipient, String message) {
        sender.send(recipient, message);
    }
}
