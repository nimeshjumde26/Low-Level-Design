package com.Nimesh.lld.SOLID.OCP.BadCode;

public class PaymentProcessor {
    public void processPayment(String paymentMethod , double amount) throws IllegalAccessException {

        if(paymentMethod.equals("CreditCard")){
            System.out.println("Making payment via Credit Card : " + amount);
        }
        else if(paymentMethod.equals("DebitCard")){
            System.out.println("Making payment via Debit Card : " + amount);
        }
        else if(paymentMethod.equals("PayPal")){
            System.out.println("Making payment via PayPal : " + amount);
        }
        else{
            throw new IllegalAccessException("Unsupported payment method " + paymentMethod);
        }
    }
}
