package com.intugratic.service.impl;

import com.intugratic.service.PrinterService;
import com.intugratic.util.NetworkPrinterConnection;
import com.intugratic.util.PrinterConnection;
import org.springframework.stereotype.Service;

@Service
public class PrinterServiceImpl implements PrinterService {

    @Override
    public void printTestReceipt() {

        PrinterConnection printer =
                new NetworkPrinterConnection("127.0.0.1", 9100);

        if (printer.connect()) {

            String receipt =
                    "\n===== CAFE JAVA =====\n" +
                            "Coffee        ₹120\n" +
                            "Sandwich      ₹80\n" +
                            "--------------------\n" +
                            "Total         ₹200\n" +
                            "Thank You!\n\n";

            printer.print(receipt);
            printer.disconnect();
        }
    }
}
