package com.Nimesh.lld.BehaviouralPatterns.StatePattern.solution;

public class Train implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating ETA for Train");
        return 3;
    }

    @Override
    public String getDirection() {
        return "Directions For Train";
    }
}
