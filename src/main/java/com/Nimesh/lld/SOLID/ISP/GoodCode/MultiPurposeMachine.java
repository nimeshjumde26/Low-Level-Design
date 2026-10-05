package com.Nimesh.lld.SOLID.ISP.GoodCode;

import com.Nimesh.lld.SOLID.ISP.BadCode.Document;

public class MultiPurposeMachine implements Printer,Scanner,Copier{
    @Override
    public void copy(Document doc) {
        System.out.println("Copy Document .... ");
    }

    @Override
    public void print(Document doc) {
        System.out.println("Printing Document .... ");
    }

    @Override
    public void scan(Document doc) {
        System.out.println("Scan Document .... ");
    }
}
