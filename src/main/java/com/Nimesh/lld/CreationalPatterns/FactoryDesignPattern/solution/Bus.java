package com.Nimesh.lld.CreationalPatterns.FactoryDesignPattern.solution;

public class Bus implements Transport{
    @Override
    public void deliver() {
        System.out.println("Deliver by bus");
    }
}
