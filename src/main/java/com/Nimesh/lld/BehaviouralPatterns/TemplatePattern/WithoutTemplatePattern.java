package com.Nimesh.lld.BehaviouralPatterns.TemplatePattern;

//CSV Parser
class CSVParser{
    public void parse(){
        openFile();
        //CSV Specific Parsing logic
        System.out.println("Parsing a CSV File");
        closeFile();
    }
    private void openFile(){
        System.out.println("Opening File");
    }
    private void closeFile(){
        System.out.println("Closing File");
    }
}

//JSON Parser
class JSONParser{
    public void parse(){
        openFile();
        //JSON Specific Parsing Logic
        System.out.println("Parsing a JSON File");
        closeFile();
    }
    public void openFile(){
        System.out.println("Opening File");
    }
    public void closeFile(){
        System.out.println("Closing File");
    }
}


public class WithoutTemplatePattern {
    public static void main(String a[]){
        CSVParser csvParser = new CSVParser();
        csvParser.parse();
        JSONParser jsonParser = new JSONParser();
        jsonParser.parse();
    }
}
