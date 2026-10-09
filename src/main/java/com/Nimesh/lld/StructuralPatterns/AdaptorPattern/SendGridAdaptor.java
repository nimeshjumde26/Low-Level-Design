package com.Nimesh.lld.StructuralPatterns.AdaptorPattern;

public class SendGridAdaptor implements NotificationService{

    private SendGridService  sendGridService;

    public SendGridAdaptor(SendGridService sendGridService){
        this.sendGridService = sendGridService;
    }

    @Override
    public void send(String to, String subject, String body) {
        //Adaptor Method -> Convert parameters and calls to SendGrid Method
        sendGridService.sendEmail(to,subject,body);

    }
}
