package com.Nimesh.lld.CreationalPatterns.FactoryDesignPattern.solution;

public class TransportService {
    public static void main(String a[]){
        Transport vehicle = TransportFactory.createTransport("car");
        vehicle.deliver();
    }
}
