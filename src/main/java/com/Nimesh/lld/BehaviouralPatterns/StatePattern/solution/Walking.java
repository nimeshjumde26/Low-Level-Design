package com.Nimesh.lld.BehaviouralPatterns.StatePattern.solution;

public class Walking implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating Walking ETA");
        return 10;
    }

    @Override
    public String getDirection() {
        return "Directions For Walking";
    }
}
