package org.example.NotificationCentre;

public class HNMSMSNotification implements SMSNotification{
    @Override
    public void message() {
        System.out.println("HNM SMS");
    }
}
