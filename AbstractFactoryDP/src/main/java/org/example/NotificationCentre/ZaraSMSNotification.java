package org.example.NotificationCentre;

public class ZaraSMSNotification implements SMSNotification{
    @Override
    public void message() {
        System.out.println("Zara SMS");
    }
}
