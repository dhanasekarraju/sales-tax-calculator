package com.example.salestax.service;

import com.example.salestax.model.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tax Calculator Tests")
class TaxCalculatorTest {

    private TaxCalculator taxCalculator;

    @BeforeEach
    void setUp() {
        taxCalculator = new TaxCalculator();
    }

    @Test
    @DisplayName("Should calculate no tax for exempt non-imported item")
    void shouldCalculateNoTaxForExemptNonImportedItem() {
        Item book = new Item("book", new BigDecimal("12.49"), true, false, 1);
        
        BigDecimal tax = taxCalculator.calculateTax(book);
        
        assertNotNull(tax);
        assertEquals(new BigDecimal("0.00"), tax);
    }

    @Test
    @DisplayName("Should calculate basic tax for non-exempt item")
    void shouldCalculateBasicTaxForNonExemptItem() {
        Item musicCD = new Item("music CD", new BigDecimal("14.99"), false, false, 1);
        
        BigDecimal tax = taxCalculator.calculateTax(musicCD);
        
        assertNotNull(tax);
        assertEquals(new BigDecimal("1.50"), tax);
    }

    @Test
    @DisplayName("Should calculate import duty for imported exempt item")
    void shouldCalculateImportDutyForImportedExemptItem() {
        Item importedChocolates = new Item("imported box of chocolates", new BigDecimal("10.00"), true, true, 1);
        
        BigDecimal tax = taxCalculator.calculateTax(importedChocolates);
        
        assertNotNull(tax);
        assertEquals(new BigDecimal("0.50"), tax);
    }

    @Test
    @DisplayName("Should calculate both taxes for imported non-exempt item")
    void shouldCalculateBothTaxesForImportedNonExemptItem() {
        Item importedPerfume = new Item("imported bottle of perfume", new BigDecimal("47.50"), false, true, 1);
        
        BigDecimal tax = taxCalculator.calculateTax(importedPerfume);
        
        assertNotNull(tax);
        assertEquals(new BigDecimal("7.15"), tax);
    }

    @Test
    @DisplayName("Should round up to nearest 0.05")
    void shouldRoundUpToNearest005() {
        Item item = new Item("test item", new BigDecimal("18.99"), false, false, 1);
        
        BigDecimal tax = taxCalculator.calculateTax(item);
        
        assertNotNull(tax);
        assertEquals(new BigDecimal("1.90"), tax);
    }

    @Test
    @DisplayName("Should calculate price including tax correctly")
    void shouldCalculatePriceIncludingTax() {
        Item musicCD = new Item("music CD", new BigDecimal("14.99"), false, false, 1);
        
        BigDecimal priceIncludingTax = taxCalculator.calculatePriceIncludingTax(musicCD);
        
        assertNotNull(priceIncludingTax);
        assertEquals(new BigDecimal("16.49"), priceIncludingTax);
    }

    @Test
    @DisplayName("Should handle zero price correctly")
    void shouldHandleZeroPriceCorrectly() {
        Item freeItem = new Item("free sample", new BigDecimal("0.00"), false, false, 1);
        
        BigDecimal tax = taxCalculator.calculateTax(freeItem);
        BigDecimal priceIncludingTax = taxCalculator.calculatePriceIncludingTax(freeItem);
        
        assertNotNull(tax);
        assertNotNull(priceIncludingTax);
        assertEquals(new BigDecimal("0.00"), tax);
        assertEquals(new BigDecimal("0.00"), priceIncludingTax);
    }
}
