package com.intugratic.util;

public class UsbPrinterConnection implements PrinterConnection {

    private final String printerName;

    public UsbPrinterConnection(String printerName) {
        this.printerName = printerName;
    }

    @Override
    public boolean connect() {
        System.out.println("USB Printer connected: " + printerName);
        return true;
    }

    @Override
    public void print(String data) {
        System.out.println("USB Printing...");
        System.out.println(data);
    }

    @Override
    public void disconnect() {
        System.out.println("USB Printer disconnected");
    }
}
