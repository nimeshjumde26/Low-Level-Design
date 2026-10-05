package com.Nimesh.lld.Basics.Oops;

public class Client {
    public static void main(String a[]){
        paymentService ps = new paymentService();
        ps.addPaymentMethod("NimeshDebitCard",new DebitCard("1235","Nimesh Jumde"));
        ps.addPaymentMethod("NimeshCreditCard",new CreditCard("5678","Nimesh Jumde"));
        ps.addPaymentMethod("NimeshUpi",new Upi("Nimesh26"));
        ps.addPaymentMethod("NimeshWallet",new Wallet());

        ps.makePayment("NimeshUpi");
        ps.makePayment("NimeshDebitCard");
        ps.makePayment("NimeshCreditCard");
        ps.makePayment("NimeshWallet");
    }
}
