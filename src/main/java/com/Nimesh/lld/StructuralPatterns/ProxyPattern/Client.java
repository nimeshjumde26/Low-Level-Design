package com.Nimesh.lld.StructuralPatterns.ProxyPattern;

public class Client {
    public static void main(String a[]){
        Image image = new ProxyImage("Dog.png");
        Image image2 = new ProxyImage("Dog.png");

        //Here, the RealImage is loaded every time we create it ,
        //which can be inefficient if the image is not always required.
        image.display();
        image.display();
    }
}
