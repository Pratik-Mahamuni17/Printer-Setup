package com.intugratic.util;

public interface PrinterConnection {

    boolean connect();

    void print(String data);

    void disconnect();
}
