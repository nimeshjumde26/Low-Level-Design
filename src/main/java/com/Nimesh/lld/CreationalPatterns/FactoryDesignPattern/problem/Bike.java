package com.Nimesh.lld.CreationalPatterns.FactoryDesignPattern.problem;

public class Bike implements Transport{
    @Override
    public void deliver() {
        System.out.println("Deliver by bike");
    }
}
