package org.example.NotificationCentre;

public class HNMEmailNotification implements EmailNotification {
    @Override
    public void mail() {
        System.out.println("HNM Mail");
    }
}
