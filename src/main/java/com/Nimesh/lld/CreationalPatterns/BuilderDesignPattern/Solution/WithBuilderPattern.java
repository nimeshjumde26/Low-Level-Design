package com.Nimesh.lld.CreationalPatterns.BuilderDesignPattern.Solution;

public class WithBuilderPattern {
    public static void main(String a[]){
        House house = new House.HouseBuilder("Concrete", "Wooden", "Tile")
                .setGarden(true)
                .setSwimmingPool(false)
                .setGarage(false)
                .build();

        System.out.println(house);
    }
}
