package org.example.NotificationCentre;

public interface NotificationFactory {
    SMSNotification createSMS();
    EmailNotification createEmail();
}
