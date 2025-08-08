package com.example.salestax.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Item Model Tests")
class ItemTest {

    @Test
    @DisplayName("Should create valid item")
    void shouldCreateValidItem() {
        Item item = new Item("book", new BigDecimal("12.49"), true, false, 1);
        
        assertEquals("book", item.getName());
        assertEquals(new BigDecimal("12.49"), item.getShelfPrice());
        assertTrue(item.isExempt());
        assertFalse(item.isImported());
        assertEquals(1, item.getQuantity());
    }

    @Test
    @DisplayName("Should throw exception for null name")
    void shouldThrowExceptionForNullName() {
        assertThrows(NullPointerException.class, () -> 
            new Item(null, new BigDecimal("12.49"), true, false, 1));
    }

    @Test
    @DisplayName("Should throw exception for null price")
    void shouldThrowExceptionForNullPrice() {
        assertThrows(NullPointerException.class, () -> 
            new Item("book", null, true, false, 1));
    }

    @Test
    @DisplayName("Should throw exception for negative price")
    void shouldThrowExceptionForNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Item("book", new BigDecimal("-1.00"), true, false, 1));
    }

    @Test
    @DisplayName("Should throw exception for zero quantity")
    void shouldThrowExceptionForZeroQuantity() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Item("book", new BigDecimal("12.49"), true, false, 0));
    }

    @Test
    @DisplayName("Should handle equals and hashCode correctly")
    void shouldHandleEqualsAndHashCodeCorrectly() {
        Item item1 = new Item("book", new BigDecimal("12.49"), true, false, 1);
        Item item2 = new Item("book", new BigDecimal("12.49"), true, false, 1);
        Item item3 = new Item("music CD", new BigDecimal("14.99"), false, false, 1);

        assertEquals(item1, item2);
        assertNotEquals(item1, item3);
        assertEquals(item1.hashCode(), item2.hashCode());
        assertNotEquals(item1.hashCode(), item3.hashCode());
    }
}
