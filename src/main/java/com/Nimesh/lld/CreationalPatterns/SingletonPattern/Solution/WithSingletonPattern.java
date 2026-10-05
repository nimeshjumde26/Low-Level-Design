package com.Nimesh.lld.CreationalPatterns.SingletonPattern.Solution;

public class WithSingletonPattern {
    public static void main(String a[]){
        AppSettings appSettings = AppSettings.getInstance();
        AppSettings appSettings1 = AppSettings.getInstance();

        System.out.println(appSettings.getApiKey());
        System.out.println(appSettings1.getApiKey());

        System.out.println(appSettings == appSettings1);
    }
}
