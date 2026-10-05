package com.Nimesh.lld.Basics.Oops;

public class Upi implements PaymentMethod {

    String upiId;

    public Upi(String id) {
        this.upiId = id;
    }

    @Override
    public void pay() {
        System.out.println("Making payment vis upi " + upiId);
    }
}
