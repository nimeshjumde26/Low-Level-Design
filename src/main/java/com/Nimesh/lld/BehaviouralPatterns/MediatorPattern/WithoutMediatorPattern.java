package com.Nimesh.lld.BehaviouralPatterns.MediatorPattern;

//Chat System
class User{
    private String name;

    public User(String name){
        this.name = name;
    }

    public void sendMessage(String msg , User recipient){
        System.out.println(this.name + " sending " + msg +" to " + recipient.name);
    }

    public String getName(){
        return name;
    }
}

public class WithoutMediatorPattern {
    public static void main(String a[]){
        User rahul = new User("Rahul");
        User amit = new User("Amit");
        User neha = new User("neha");

        rahul.sendMessage("Hello",amit);
        rahul.sendMessage("Hello",neha);
    }
}
