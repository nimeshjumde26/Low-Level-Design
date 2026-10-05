package com.Nimesh.lld.BehaviouralPatterns.ObserverPattern;

import java.util.ArrayList;
import java.util.List;

//Observer Interface
interface Observer{
    void update(float temp);
}

//Subject Interface
interface Subject{
    void attach(Observer obs);
    void detach(Observer obs);
    void notifyObservers();
}

//Weather Station
class WeathersStation implements Subject{

    private float temperature;
    private List<Observer> observerList;

    public WeathersStation(){
        observerList = new ArrayList<>();
    }

    public void setTemperature(float temperature){
        this.temperature = temperature;
        notifyObservers();
    }

    @Override
    public void attach(Observer obs) {
        observerList.add(obs);
    }

    @Override
    public void detach(Observer obs) {
        observerList.remove(obs);
    }

    @Override
    public void notifyObservers() {
        for(Observer obs : observerList){
            obs.update(temperature); //Run time polymorphism
        }
    }
}

class DisplayDevices implements Observer{
    String name;

    public DisplayDevices(String deviceName){
        this.name = deviceName;
    }

    @Override
    public void update(float temp) {
        System.out.println("Temp on " + name + "device is " + temp);
    }
}

class MobileDevice implements Observer{

    @Override
    public void update(float temp) {
        System.out.println("Temp on mobile is : " + temp);
    }
}

public class WithObserverPattern {
    public static void main(String a[]){
        //Creates a Publisher
        WeathersStation weathersStation = new WeathersStation();

        //Create a subscriber
        DisplayDevices displayDevices = new DisplayDevices("Samsung LCD");
        MobileDevice mobileDevice = new MobileDevice();

        //Attach
        weathersStation.attach(displayDevices);
        weathersStation.attach(mobileDevice);

        //Set temp
        weathersStation.setTemperature(25);

        //Detach
        weathersStation.detach(mobileDevice);

        weathersStation.setTemperature(26);
    }
}
