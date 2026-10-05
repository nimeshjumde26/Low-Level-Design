package com.Nimesh.lld.Basics.Oops;

import java.util.HashMap;

public class paymentService {

    //Storing + Making Payments
    HashMap<String, PaymentMethod> paymentMethod;

    public paymentService(){
        paymentMethod = new HashMap<>();
    }

    public void addPaymentMethod(String name , PaymentMethod pm){
        paymentMethod.put(name,pm);
    }
    public void makePayment(String name){
        PaymentMethod pm = paymentMethod.get(name);
        pm.pay(); // Run time polymorphism
    }

}
