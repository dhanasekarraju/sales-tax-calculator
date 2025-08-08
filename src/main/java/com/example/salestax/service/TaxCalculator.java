package com.example.salestax.service;

import com.example.salestax.model.Item;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TaxCalculator {
    
    private static final BigDecimal BASIC_TAX_RATE = new BigDecimal("0.10");
    private static final BigDecimal IMPORT_DUTY_RATE = new BigDecimal("0.05");
    private static final BigDecimal ROUNDING_INCREMENT = new BigDecimal("0.05");

    public BigDecimal calculateTax(Item item) {
        BigDecimal totalTaxRate = BigDecimal.ZERO;

        if (!item.isExempt()) {
            totalTaxRate = totalTaxRate.add(BASIC_TAX_RATE);
        }

        if (item.isImported()) {
            totalTaxRate = totalTaxRate.add(IMPORT_DUTY_RATE);
        }

        BigDecimal taxAmount = item.getShelfPrice().multiply(totalTaxRate);

        return roundUpToNearest005(taxAmount);
    }

    public BigDecimal calculatePriceIncludingTax(Item item) {
        return item.getShelfPrice().add(calculateTax(item));
    }

    private BigDecimal roundUpToNearest005(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal divided = amount.divide(ROUNDING_INCREMENT, 10, RoundingMode.CEILING);
        BigDecimal rounded = divided.setScale(0, RoundingMode.CEILING);
        return rounded.multiply(ROUNDING_INCREMENT).setScale(2, RoundingMode.HALF_UP);
    }
}
