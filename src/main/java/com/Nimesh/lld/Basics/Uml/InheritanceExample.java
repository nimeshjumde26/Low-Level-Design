package com.Nimesh.lld.Basics.Uml;

//superclass Animal
class Animal{
    public void eat(){
        System.out.println("This animal is eating");
    }
}

//subclass : Dog (inherits from animal)
class Dog extends Animal{
    public void bark(){
        System.out.println("The Dog is Barking");
    }
}


public class InheritanceExample {
    public static void main(String a[]) {
        Animal animal = new Animal();
        Dog dog = new Dog();

        dog.eat();
        dog.bark();
    }
}
