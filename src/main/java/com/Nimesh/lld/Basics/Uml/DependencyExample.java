package com.Nimesh.lld.Basics.Uml;

import javax.print.Doc;

//Document class provides content to be printed
class Document{
    private String content;

    public Document(String content){
        this.content = content;
    }
    public String getContent(){
        return content;
    }
}

//Printer class (depends on Document to print)
class Printer{
    public void print(Document doc){
        System.out.println("Printing document : " + doc.getContent());
    }
}

//Main class demonstrating Dependency relationship
public class DependencyExample {
    public static void main(String a[]){
        Document doc = new Document("Dependency Injection Example ");
        Printer printer = new Printer();

        //Printer depends on document to print its content
        printer.print(doc);
    }
}
