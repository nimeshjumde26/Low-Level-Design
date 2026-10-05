package com.Nimesh.lld.BehaviouralPatterns.IteratorPattern.WithoutIteratorPattern;

public class ClientV1 {
    public static void main(String a[]){
        BookCollection bookCollection = new BookCollection();
        bookCollection.addBook(new Book("C++ Book"));
        bookCollection.addBook(new Book("Java Book"));
        bookCollection.addBook(new Book("Python Book"));

        for(int i = 0 ; i<bookCollection.getBook().size() ; i++){
            System.out.println(bookCollection.getBook().get(i));
        }
    }
}
