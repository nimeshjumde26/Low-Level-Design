package com.Nimesh.lld.BehaviouralPatterns.StatePattern.solution;

public class WithStatePattern {
    public static void main(String a[]){
        DirectionService service = new DirectionService(new Car());
        service.setTransportationMode(new Cycling());

        System.out.println("ETA: " + service.getETA());
        System.out.println("Direction: " + service.getDirection());
    }

}
