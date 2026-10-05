package com.Nimesh.lld.SOLID.LSP.BadCode;

public class Main {
    public static void main(String a[]) {
        File file = new ReadOnlyFile();
        file.read();
        file.write();
    }
}
