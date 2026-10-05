package com.Nimesh.lld.BehaviouralPatterns.IteratorPattern.WithoutIteratorPattern;

import java.util.ArrayList;
import java.util.List;

public class BookCollection {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
    }
    public List<Book> getBook(){
        return books;
    }
}
