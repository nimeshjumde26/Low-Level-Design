package com.Nimesh.lld.StructuralPatterns.DecoratorPattern.Solution;

public class PizzaApp2 {
    public static void main(String a[]){
        //Basic Pizza
        Pizza pizza = new BasicPizza();

        //Add cheese
        pizza = new CheeseDecorator(pizza);

        //Add Olives
        pizza = new OliveDecorator(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
    }
}
