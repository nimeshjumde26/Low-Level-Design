package com.Nimesh.lld.SOLID.SRP.BadCode;

public class Invoice {

    public double amount;

    public Invoice(double amount){
        this.amount = amount;
    }

    //Additional Functionality
    public void generateInvoice(){
        System.out.println("Invoice generated and printed for amount " + amount);
    }

    public void saveToDatabase(){
        System.out.println("Savoing Invoice to Database ");
    }

    public void sendEmailNotification(){
        System.out.println("Sending email notification for invoice ");
    }
}
