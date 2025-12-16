package com.intugratic.controller;

import com.intugratic.service.PrinterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrintController {

    private final PrinterService printerService;

    public PrintController(PrinterService printerService) {
        this.printerService = printerService;
    }

    @GetMapping("/print")
    public String print() {
        printerService.printTestReceipt();
        return "Print request sent to QZ Tray";
    }
}
