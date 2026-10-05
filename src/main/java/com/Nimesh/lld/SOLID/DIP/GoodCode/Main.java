package com.Nimesh.lld.SOLID.DIP.GoodCode;

public class Main {
    public static void main(String a[]){
        NotificationService emailNotification = new NotificationService(new EmailService());
        emailNotification.notify("Your order has been shipped");

        NotificationService smsNotification = new NotificationService(new SMSService());
        smsNotification.notify("OTP 1234");
    }
}
