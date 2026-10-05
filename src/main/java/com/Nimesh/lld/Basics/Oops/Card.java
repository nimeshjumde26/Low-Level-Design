package com.Nimesh.lld.Basics.Oops;

abstract public class Card implements PaymentMethod {

    protected String cardNo;

    protected String userName;

    public Card(String cardNo , String name){
        this.cardNo = cardNo;
        this.userName = name;
    }

    public String getCardNo(){
        return cardNo;
    }
    public String getUserName(){
        return userName;
    }

    //abstract void pay();
    //we use abstract because we dont know payment is by debit or credit
    //for method to be abstract class should also be abstract
    //abstract method should be implemented in all child classes

}
