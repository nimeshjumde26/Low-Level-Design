package com.Nimesh.lld.StructuralPatterns.AdaptorPattern;

import com.Nimesh.lld.SOLID.DIP.BadCode.EmailService;

import java.security.PublicKey;

public class Client {
    public static void main(String a[]){
        NotificationService emailService = new EmailNotificationService();
        emailService.send("customer@google.com","order confirmation","Your order has been placed");

        //NotificationService sendGridEmailService = new SendGridService();
        NotificationService emailServiceUsingSendGrid = new SendGridAdaptor(new SendGridService());
        emailServiceUsingSendGrid.send("customer@yahoo.com","Received order","order has been received");
    }
}
