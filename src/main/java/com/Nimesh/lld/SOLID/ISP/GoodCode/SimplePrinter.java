package com.Nimesh.lld.SOLID.ISP.GoodCode;

import com.Nimesh.lld.SOLID.ISP.BadCode.Document;

public class SimplePrinter implements Printer{
    @Override
    public void print(Document doc) {
        System.out.println("Printing Document .... ");
    }
}
