package com.Nimesh.lld.SOLID.ISP.BadCode;

public class SimplePrinter implements Machine{
    @Override
    public void print(Document doc) {
        System.out.println("Printing Document .... ");
    }

    @Override
    public void scan(Document doc) {
        throw new UnsupportedOperationException("Sacn not supported.");
    }

    @Override
    public void copy(Document doc) {
        throw new UnsupportedOperationException("Copy not supported.");
    }
}
