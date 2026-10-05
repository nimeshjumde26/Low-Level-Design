package com.Nimesh.lld.SOLID.ISP.BadCode;

public class MultiPurposeMachine implements Machine{
    @Override
    public void print(Document doc) {
        System.out.println("Printing Document .... ");
    }

    @Override
    public void scan(Document doc) {
        System.out.println("Sacn Document .... ");
    }

    @Override
    public void copy(Document doc) {
        System.out.println("Copy Document .... ");
    }
}
