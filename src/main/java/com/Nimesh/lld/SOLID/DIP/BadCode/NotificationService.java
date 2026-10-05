package com.Nimesh.lld.SOLID.DIP.BadCode;

public class NotificationService {

    private EmailService emailService;
    private SMSService smsService;

    public NotificationService(){
        this.emailService = new EmailService();
        this.smsService = new SMSService();
    }

    public void notifyByEmail(String msg){
        emailService.sendEmails(msg);
    }

    public void notifyBySMS(String msg){
        smsService.sendSMS(msg);
    }
}
