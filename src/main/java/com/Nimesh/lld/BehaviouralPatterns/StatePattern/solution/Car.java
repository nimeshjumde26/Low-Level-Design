package com.Nimesh.lld.BehaviouralPatterns.StatePattern.solution;

public class Car implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating ETA For Car");
        return 2;
    }

    @Override
    public String getDirection() {
        return "Directions For Car";
    }
}
