package com.Nimesh.lld.BehaviouralPatterns.ObserverPattern;

class DisplayDevice{
    public void showTemp(Float temp){
        System.out.println("Current Temp : " + temp + " C");
    }
}

class WeatherStation{
    private float temperature;
    private DisplayDevice displayDevice;

    public WeatherStation(DisplayDevice displayDevice){
        this.displayDevice = displayDevice;
    }

    public void setTemperature(float temp){
        this.temperature = temp;
        notifyDevice();
    }
    public void notifyDevice(){
        displayDevice.showTemp(temperature);
    }
}

public class WithoutObserverPattern {
    public static void main(String a[]){
        DisplayDevice device = new DisplayDevice();
        WeatherStation station = new WeatherStation(device);

        //Tight coupling between station and device
        station.setTemperature(26);
        station.setTemperature(30);
    }
}
