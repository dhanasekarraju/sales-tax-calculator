package com.example.salestax.service;

import com.example.salestax.model.Receipt;
import com.example.salestax.model.ShoppingBasket;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;

@Service
@Slf4j
public class BasketProcessor {
    
    private final ReceiptGenerator receiptGenerator;
    private final DecimalFormat currencyFormat;

    @Autowired
    public BasketProcessor(ReceiptGenerator receiptGenerator) {
        this.receiptGenerator = receiptGenerator;
        this.currencyFormat = new DecimalFormat("0.00");
    }

    public void processAndPrintReceipt(ShoppingBasket basket) {
        Receipt receipt = receiptGenerator.generateReceipt(basket);
        printReceipt(receipt);
    }

    private void printReceipt(Receipt receipt) {

        for (Receipt.ReceiptItem item : receipt.getItems()) {
            String quantityPrefix = item.getQuantity() > 1 ? item.getQuantity() + " " : "1 ";
            log.info("%s%s: %s%n",
                quantityPrefix, 
                item.getName(), 
                currencyFormat.format(item.getPriceIncludingTax()));
        }

        System.out.printf("Sales Taxes: %s%n", currencyFormat.format(receipt.getTotalTax()));
        System.out.printf("Total: %s%n", currencyFormat.format(receipt.getTotalCost()));
    }
}
