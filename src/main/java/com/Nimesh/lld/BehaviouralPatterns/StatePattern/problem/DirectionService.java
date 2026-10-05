package com.Nimesh.lld.BehaviouralPatterns.StatePattern.problem;

enum TransportationMode{
    WALKING,CYCLING,CAR,TRAIN
}
public class DirectionService {

    private TransportationMode mode;

    public DirectionService(TransportationMode mode){
        this.mode = mode;
    }

    public void setMode(TransportationMode mode){
        this.mode = mode;
    }

    //Method to calculate ETA Based on transportation mode
    public int getETA(){
        switch(mode){
            case WALKING :
                System.out.println("Calculating ETA For walking");
                return 10;
            case CYCLING:
                System.out.println("Calculating ETA For Cycling");
                return 5;
            case CAR:
                System.out.println("Calculating ETA For Car");
                return 3;
            case TRAIN:
                System.out.println("Calculating ETA For Train");
                return 2;
            default:
                throw new IllegalArgumentException("Unknown Mode");
        }
    }

    public String getDirection(){
        switch(mode){
            case WALKING :
                return "Direction for walking : Head north for 500 m";
            case CYCLING :
                return "Direction for cycling : Take the bike lane on Elm Street";
            case CAR :
                return "Direction for Driving : Use highway 50 towards downtown";
            case TRAIN :
                return "Direction for train : Board the Red line at Central Station";
            default :
                return "No direction available for the selected mode";

        }
    }
}
