package com.Nimesh.lld.StructuralPatterns.FacadePattern.Solution;

public class ApiGateway {

    UserService userService;
    OrderService orderService;
    PaymentService paymentService;

    public ApiGateway() {
        this.userService = new UserService();
        this.orderService = new OrderService();
        this.paymentService = new PaymentService();
    }

    public String getFullOrderDetails(String userId , String orderId , String paymentId){
            String userDetails = userService.getUserDetails(userId);
            String orderDetails = orderService.getOrderDetails(orderId);
            String paymentDetails = paymentService.processPayment(paymentId);
            return userDetails +"\n" + orderDetails +"\n" + paymentDetails;

    }

}
