package org.example.NotificationCentre;

public class ZaraEmailNotification implements EmailNotification{
    @Override
    public void mail() {
        System.out.println("Zara Mail");
    }
}
