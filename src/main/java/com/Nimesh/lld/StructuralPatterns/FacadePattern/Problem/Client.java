package com.Nimesh.lld.StructuralPatterns.FacadePattern.Problem;

public class Client {
    public static void main(String a[]){
        UserService userService = new UserService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();

        System.out.println(userService.getUserDetails("123"));
        System.out.println(orderService.getOrderDetails("456"));
        System.out.println(paymentService.processPayment("789"));
    }
}
