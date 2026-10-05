package com.Nimesh.lld.BehaviouralPatterns.StrategyPattern;

interface PaymentStrategy{
    void processPayment();
}

//Concrete strategy : Credit Card
class CreditCardPayment implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making Payment via Credit Card");
    }
}

//Concrete strategy : Debit Card
class DebitCardPayment implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making Payment via Debit Card");
    }
}

//Concrete strategy : UPI
class UPI implements PaymentStrategy{

    @Override
    public void processPayment() {
        System.out.println("Making Payment via UPI");
    }
}

class PaymentService2{
    private PaymentStrategy startegy;

    public void setPaymentStrategy(PaymentStrategy strategy){
        this.startegy = strategy;
    }
    public void pay(){
        startegy.processPayment(); //polymorphic behaviour
    }
}

public class WithStrategyPattern {
    public static void main(String a[]){
        PaymentService2 service2 = new PaymentService2();
        service2.setPaymentStrategy(new CreditCardPayment());
        service2.pay();
    }
}
