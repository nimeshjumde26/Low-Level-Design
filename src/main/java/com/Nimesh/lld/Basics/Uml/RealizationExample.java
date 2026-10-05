package com.Nimesh.lld.Basics.Uml;

//Payment interface
interface Payment{
    void pay(double amount);
}

//Class implementing the payment interface
class CreditCardPayment implements Payment{
    public void pay(double amount){
        System.out.println("Paid $ :" + amount + " using Credit Card.");
    }
}

public class RealizationExample {
    public static void main(String a[]){
        CreditCardPayment creditCardPayment = new CreditCardPayment();

        creditCardPayment.pay(1000);
    }
}
