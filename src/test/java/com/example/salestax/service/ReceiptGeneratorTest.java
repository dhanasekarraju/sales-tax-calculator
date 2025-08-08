package com.example.salestax.service;

import com.example.salestax.model.Receipt;
import com.example.salestax.model.ShoppingBasket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Receipt Generator Tests")
class ReceiptGeneratorTest {

    @Mock
    private TaxCalculator taxCalculator;

    private ReceiptGenerator receiptGenerator;

    @BeforeEach
    void setUp() {
        receiptGenerator = new ReceiptGenerator(taxCalculator);
    }

    @Test
    @DisplayName("Should generate receipt for basket 1")
    void shouldGenerateReceiptForBasket1() {
        // Mock tax calculator responses
        when(taxCalculator.calculateTax(any())).thenReturn(
            new BigDecimal("0.00"), // book
            new BigDecimal("1.50"), // music CD
            new BigDecimal("0.00")  // chocolate bar
        );
        when(taxCalculator.calculatePriceIncludingTax(any())).thenReturn(
            new BigDecimal("12.49"), // book
            new BigDecimal("16.49"), // music CD
            new BigDecimal("0.85")   // chocolate bar
        );

        ShoppingBasket basket = ShoppingBasket.builder()
            .addItem("book", 12.49, true, false)
            .addItem("music CD", 14.99, false, false)
            .addItem("chocolate bar", 0.85, true, false)
            .build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);

        assertNotNull(receipt);
        assertEquals(3, receipt.getItems().size());
        // Note: Actual values will depend on mock setup
        assertNotNull(receipt.getTotalTax());
        assertNotNull(receipt.getTotalCost());
    }

    @Test
    @DisplayName("Should generate receipt for basket 2")
    void shouldGenerateReceiptForBasket2() {
        // Mock tax calculator responses
        when(taxCalculator.calculateTax(any())).thenReturn(
            new BigDecimal("0.50"), // imported box of chocolates
            new BigDecimal("7.15")  // imported bottle of perfume
        );
        when(taxCalculator.calculatePriceIncludingTax(any())).thenReturn(
            new BigDecimal("10.50"), // imported box of chocolates
            new BigDecimal("54.65")  // imported bottle of perfume
        );

        ShoppingBasket basket = ShoppingBasket.builder()
            .addItem("imported box of chocolates", 10.00, true, true)
            .addItem("imported bottle of perfume", 47.50, false, true)
            .build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);

        assertNotNull(receipt);
        assertEquals(2, receipt.getItems().size());
        // Note: Actual values will depend on mock setup
        assertNotNull(receipt.getTotalTax());
        assertNotNull(receipt.getTotalCost());
    }

    @Test
    @DisplayName("Should generate receipt for basket 3")
    void shouldGenerateReceiptForBasket3() {
        // Mock tax calculator responses
        when(taxCalculator.calculateTax(any())).thenReturn(
            new BigDecimal("4.20"), // imported bottle of perfume
            new BigDecimal("0.00"), // bottle of perfume
            new BigDecimal("0.00"), // packet of headache pills
            new BigDecimal("0.60")  // imported box of chocolates
        );
        when(taxCalculator.calculatePriceIncludingTax(any())).thenReturn(
            new BigDecimal("32.19"), // imported bottle of perfume
            new BigDecimal("18.99"), // bottle of perfume
            new BigDecimal("9.75"),  // packet of headache pills
            new BigDecimal("11.85")  // imported box of chocolates
        );

        ShoppingBasket basket = ShoppingBasket.builder()
            .addItem("imported bottle of perfume", 27.99, false, true)
            .addItem("bottle of perfume", 18.99, false, false)
            .addItem("packet of headache pills", 9.75, true, false)
            .addItem("imported box of chocolates", 11.25, true, true)
            .build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);

        assertNotNull(receipt);
        assertEquals(4, receipt.getItems().size());
        // Note: Actual values will depend on mock setup
        assertNotNull(receipt.getTotalTax());
        assertNotNull(receipt.getTotalCost());
    }

    @Test
    @DisplayName("Should generate receipt for empty basket")
    void shouldGenerateReceiptForEmptyBasket() {
        ShoppingBasket emptyBasket = ShoppingBasket.builder().build();

        Receipt receipt = receiptGenerator.generateReceipt(emptyBasket);

        assertNotNull(receipt);
        assertTrue(receipt.getItems().isEmpty());
        assertEquals(new BigDecimal("0.00"), receipt.getTotalTax());
        assertEquals(new BigDecimal("0.00"), receipt.getTotalCost());
    }
}
