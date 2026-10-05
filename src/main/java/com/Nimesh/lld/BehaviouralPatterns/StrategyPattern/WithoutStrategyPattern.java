package com.Nimesh.lld.BehaviouralPatterns.StrategyPattern;

class PaymentService{
    public void processPayment(String paymentMethod){
        if(paymentMethod.equals("Credit Card")){
            System.out.println("Making payment via Credit Card");
        }
        else if(paymentMethod.equals("Debit Card")){
            System.out.println("Making payment via Debit Card");
        }
        else if(paymentMethod.equals("UPI")){
            System.out.println("Making payment via UPI");
        }
        else{
            System.out.println("Unsupported Payment Method");
        }
    }
}
public class WithoutStrategyPattern {
    public static void main(String a[]){
        PaymentService paymentService = new PaymentService();
        //paymentService.processPayment("Credit Card");
        //paymentService.processPayment("Debit Card");
        //paymentService.processPayment("UPI");
        //paymentService.processPayment("Crypto");
    }
}
