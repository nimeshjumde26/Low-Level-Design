package com.Nimesh.lld.CreationalPatterns.SingletonPattern.Solution;

public class AppSettings {

    //step 1 : private static instance of class
    private static AppSettings instance;

    private String databaseUrl;

    private String apiKey;

    //step 2 : make constructor private to prevent direct object creation
    private AppSettings(){
        //Read Setting from config file

        databaseUrl = "jdbc:mysql://localhost:3306/mydatabase";
        apiKey = "12345-ABCDE";
    }

    //step 3 : public static method to get the single instance of these class
    public static AppSettings getInstance(){
        if(instance == null){
            instance = new AppSettings();
        }
        return instance;
    }

    public String getDatabaseUrl(){
        return databaseUrl;
    }
    public String getApiKey(){
        return apiKey;
    }
}
