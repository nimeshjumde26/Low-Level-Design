package com.Nimesh.lld.StructuralPatterns.FacadePattern.Solution;

public class Client {
    public static void main(String a[]){

        ApiGateway api = new ApiGateway();

        System.out.println(api.getFullOrderDetails("123","456","789"));
    }
}
