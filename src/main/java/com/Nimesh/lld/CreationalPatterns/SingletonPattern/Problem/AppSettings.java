package com.Nimesh.lld.CreationalPatterns.SingletonPattern.Problem;

public class AppSettings {

    private String databaseUrl;

    private String apiKey;

    public AppSettings(){
        //Read Setting from config file

        databaseUrl = "jdbc:mysql://localhost:3306/mydatabase";
        apiKey = "12345-ABCDE";
    }

    public String getDatabaseUrl(){
        return databaseUrl;
    }
    public String getApiKey(){
        return apiKey;
    }
}
