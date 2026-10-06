package com.Nimesh.lld.CreationalPatterns.BuilderDesignPattern.Problem;

public class WithoutBuilderPattern {
    public static void main(String a[]){
        House house = new House("Concrete","Wood","Shingles",true,false);
        //House house2 = new House("Concrete","Wood","Shingles");
        //Constructor Explosion -> Too many Constructors
        //Difficult to understand and maintain this code
        //This is builder pattern
        System.out.println(house);
    }
}
