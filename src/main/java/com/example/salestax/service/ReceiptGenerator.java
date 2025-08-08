package com.example.salestax.service;

import com.example.salestax.model.Item;
import com.example.salestax.model.Receipt;
import com.example.salestax.model.ShoppingBasket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReceiptGenerator {
    
    private final TaxCalculator taxCalculator;

    @Autowired
    public ReceiptGenerator(TaxCalculator taxCalculator) {
        this.taxCalculator = taxCalculator;
    }

    public Receipt generateReceipt(ShoppingBasket basket) {
        List<Receipt.ReceiptItem> receiptItems = new ArrayList<>();
        BigDecimal totalTax = BigDecimal.ZERO;
        BigDecimal totalCost = BigDecimal.ZERO;

        for (Item item : basket.getItems()) {
            BigDecimal itemTax = taxCalculator.calculateTax(item);
            BigDecimal itemPriceIncludingTax = taxCalculator.calculatePriceIncludingTax(item);

            BigDecimal totalItemTax = itemTax.multiply(BigDecimal.valueOf(item.getQuantity()));
            BigDecimal totalItemPrice = itemPriceIncludingTax.multiply(BigDecimal.valueOf(item.getQuantity()));
            
            receiptItems.add(new Receipt.ReceiptItem(item.getName(), totalItemPrice, item.getQuantity()));
            
            totalTax = totalTax.add(totalItemTax);
            totalCost = totalCost.add(totalItemPrice);
        }

        return new Receipt(receiptItems, totalTax, totalCost);
    }
}
