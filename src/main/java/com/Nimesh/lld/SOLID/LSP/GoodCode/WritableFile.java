package com.Nimesh.lld.SOLID.LSP.GoodCode;

public class WritableFile implements Writable{
    @Override
    public void write() {
        System.out.println("Writing to a file .... ");
    }
}
