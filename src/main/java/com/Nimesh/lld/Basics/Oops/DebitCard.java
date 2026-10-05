package com.Nimesh.lld.Basics.Oops;

public class DebitCard extends Card {

    public DebitCard(String cardNo, String name) {
        super(cardNo, name);
    }

    @Override
    public void pay() {
        System.out.println("Making Payment via Debit Card " + cardNo);
    }
}
