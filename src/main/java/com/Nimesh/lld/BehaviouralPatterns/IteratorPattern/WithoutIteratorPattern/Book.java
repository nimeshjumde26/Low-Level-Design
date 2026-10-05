package com.Nimesh.lld.BehaviouralPatterns.IteratorPattern.WithoutIteratorPattern;

public class Book {

    private String title;

    public Book(String title){
        this.title = title;
    }

    public String getBook(){
        return title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                '}';
    }
}
