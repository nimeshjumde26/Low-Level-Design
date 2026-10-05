package com.Nimesh.lld.BehaviouralPatterns.StatePattern.problem;

public class WithoutStatePattern {
    public static void main(String a[]){
      DirectionService directionService = new DirectionService(TransportationMode.TRAIN);
      directionService.setMode(TransportationMode.CYCLING);

      System.out.println(directionService.getDirection());
      directionService.getETA();
    }
}
