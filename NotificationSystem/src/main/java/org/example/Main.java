package org.example;

public class Main {
    public static void main(String[] args) {
        // Using EmailSender
        INotificationSender emailSender = new EmailSender();
        NotificationService emailService = new NotificationService(emailSender);
        emailService.notify("user@example.com", "Welcome to our platform!");

        // Using SmsSender
        INotificationSender smsSender = new SmsSender();
        NotificationService smsService = new NotificationService(smsSender);
        smsService.notify("+1234567890", "Your code is 1234");
    }
}
