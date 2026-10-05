package com.Nimesh.lld.BehaviouralPatterns.StatePattern.solution;

public class DirectionService {

    TransportationMode transportationMode;

    public DirectionService(TransportationMode transportationMode){
        this.transportationMode = transportationMode;
    }

    public void setTransportationMode(TransportationMode mode){
        this.transportationMode = mode;
    }

    //Delegating the work to current state of concrete class
    public int getETA(){
        return transportationMode.calcETA();
    }

    public String getDirection(){
        return transportationMode.getDirection();
    }
}
