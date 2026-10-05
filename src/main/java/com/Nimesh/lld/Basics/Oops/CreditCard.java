package com.Nimesh.lld.Basics.Oops;

public class CreditCard extends Card {

    public CreditCard(String cardNo, String name) {
        super(cardNo, name);
        //These is needed because as soon as we crete object of child class it will call
        //constructor of parent class but Card() is already overridden by us
        //so we need to call parameterized constructor
    }

    @Override
    public void pay() {
        System.out.println("Making payment via Credit Card " + cardNo);
    }
}
