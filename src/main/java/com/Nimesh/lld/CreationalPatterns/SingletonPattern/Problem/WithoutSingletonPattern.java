package com.Nimesh.lld.CreationalPatterns.SingletonPattern.Problem;

public class WithoutSingletonPattern {
    public static void main(String a[]){
        AppSettings appSettings = new AppSettings();
        AppSettings appSettings1 = new AppSettings();

        System.out.println(appSettings.getApiKey());
        System.out.println(appSettings1.getApiKey());

        //More memory
        //Avoid creating copy
        //only one object should exist
        System.out.println(appSettings == appSettings1);
    }
}
