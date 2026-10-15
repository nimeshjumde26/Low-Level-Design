package com.Nimesh.lld.StructuralPatterns.ProxyPattern;

public class ProxyImage implements Image{

    private String fileName;
    //Proxy reference of real image
    private RealImage realImage;

    public ProxyImage(String fileName){
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if(realImage == null){
            //File is loaded and cached
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
