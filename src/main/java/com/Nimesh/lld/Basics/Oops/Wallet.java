package com.Nimesh.lld.Basics.Oops;

public class Wallet implements PaymentMethod {
    @Override
    public void pay() {
        System.out.println("Making Payment via Wallet");
    }
}
