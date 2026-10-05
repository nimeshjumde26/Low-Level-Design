package com.Nimesh.lld.BehaviouralPatterns.StatePattern.solution;

public class Cycling implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating ETA For Cycling");
        return 5;
    }

    @Override
    public String getDirection() {
        return "Directions For Cycling";
    }
}
