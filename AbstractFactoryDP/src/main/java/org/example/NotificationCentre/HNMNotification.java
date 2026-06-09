package org.example.NotificationCentre;

public class HNMNotification implements NotificationFactory{
    @Override
    public SMSNotification createSMS() {
        return new HNMSMSNotification();
    }

    @Override
    public EmailNotification createEmail() {
        return new HNMEmailNotification();
    }
}
