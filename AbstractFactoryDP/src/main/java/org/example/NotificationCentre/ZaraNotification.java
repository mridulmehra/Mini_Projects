package org.example.NotificationCentre;

public class ZaraNotification implements NotificationFactory{
    @Override
    public SMSNotification createSMS() {
        return new ZaraSMSNotification();
    }

    @Override
    public EmailNotification createEmail() {
        return new ZaraEmailNotification();
    }
}
