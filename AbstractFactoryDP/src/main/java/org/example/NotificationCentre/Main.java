package org.example.NotificationCentre;

class Main{
    public static void main(String[] args) {
        NotificationFactory n1 = new ZaraNotification();
        SMSNotification zaraSMS = n1.createSMS();
        zaraSMS.message();
    }
}
