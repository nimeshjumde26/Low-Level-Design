package com.Nimesh.lld.StructuralPatterns.ProxyPattern;

import java.sql.SQLOutput;

public class RealImage implements Image{

    private String filename;

    public RealImage(String filename){
        this.filename = filename;
        loadImageFromTheDisk() ; //Expensive Operation
    }
    private void loadImageFromTheDisk(){
        System.out.println("Loading Image From The Disk " + filename);
    }

    @Override
    public void display() {
        System.out.println("Displaying " + filename);
    }
}
