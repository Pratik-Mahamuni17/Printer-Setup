package com.intugratic.util;

import java.io.OutputStream;
import java.net.Socket;

public class NetworkPrinterConnection implements PrinterConnection {

    private final String host;
    private final int port;
    private Socket socket;

    public NetworkPrinterConnection(String host, int port) {
        this.host = host;
        this.port = port;
    }

    @Override
    public boolean connect() {
        try {
            socket = new Socket(host, port);
            System.out.println("Connected to QZ Tray at " + host + ":" + port);
            return true;
        } catch (Exception e) {
            System.out.println("Failed to connect to QZ Tray");
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void print(String data) {
        try {
            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(data.getBytes());
            outputStream.flush();
            System.out.println("Data sent to QZ Tray");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void disconnect() {
        try {
            socket.close();
            System.out.println("Disconnected from QZ Tray");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

