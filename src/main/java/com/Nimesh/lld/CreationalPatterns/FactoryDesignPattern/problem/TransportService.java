package com.Nimesh.lld.CreationalPatterns.FactoryDesignPattern.problem;

public class TransportService {
    public static void main(String a[]){
        //Create objects
        Transport car = new Car();
        Transport bike = new Bike();

        //add a bus object
        Transport bus = new Bus();
    }
}
