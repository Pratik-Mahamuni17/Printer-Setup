package com.intugratic.util;

public class BluetoothPrinterConnection implements PrinterConnection {

    private final String mac;

    public BluetoothPrinterConnection(String mac) {
        this.mac = mac;
    }

    @Override
    public boolean connect() {
        System.out.println("Bluetooth connected: " + mac);
        return true;
    }

    @Override
    public void print(String data) {
        System.out.println("Bluetooth Printing...");
        System.out.println(data);
    }

    @Override
    public void disconnect() {
        System.out.println("Bluetooth disconnected");
    }
}
