package com.Nimesh.lld.CreationalPatterns.FactoryDesignPattern.problem;

public class Car implements Transport{
    @Override
    public void deliver() {
        System.out.println("Deliver by car");
    }
}
