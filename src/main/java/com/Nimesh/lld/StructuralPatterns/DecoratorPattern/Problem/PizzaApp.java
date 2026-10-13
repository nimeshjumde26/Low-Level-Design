package com.Nimesh.lld.StructuralPatterns.DecoratorPattern.Problem;

public class PizzaApp {
    public static void main(String a[]){
        Pizza pizza = new CheeseOlivePizza();
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
    }
}
