package com.example.salestax.mapper;

import com.example.salestax.dto.ItemRequest;
import com.example.salestax.dto.ItemResponse;
import com.example.salestax.model.Item;
import com.example.salestax.service.TaxCalculator;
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
@DisplayName("Item Mapper Tests")
class ItemMapperTest {

    @Mock
    private TaxCalculator taxCalculator;

    private ItemMapper itemMapper;

    @BeforeEach
    void setUp() {
        itemMapper = new ItemMapper(taxCalculator);
    }

    @Test
    @DisplayName("Should convert ItemRequest to Item entity")
    void shouldConvertItemRequestToEntity() {
        // Arrange
        ItemRequest request = new ItemRequest("book", new BigDecimal("12.49"), true, false, 1);

        // Act
        Item item = itemMapper.toEntity(request);

        // Assert
        assertNotNull(item);
        assertEquals("book", item.getName());
        assertEquals(new BigDecimal("12.49"), item.getShelfPrice());
        assertTrue(item.isExempt());
        assertFalse(item.isImported());
        assertEquals(1, item.getQuantity());
    }

    @Test
    @DisplayName("Should convert Item entity to ItemResponse")
    void shouldConvertEntityToItemResponse() {
        // Arrange
        Item item = new Item("music CD", new BigDecimal("14.99"), false, false, 1);
        when(taxCalculator.calculateTax(any(Item.class))).thenReturn(new BigDecimal("1.50"));
        when(taxCalculator.calculatePriceIncludingTax(any(Item.class))).thenReturn(new BigDecimal("16.49"));

        // Act
        ItemResponse response = itemMapper.toResponse(item);

        // Assert
        assertNotNull(response);
        assertEquals("music CD", response.getName());
        assertEquals(new BigDecimal("14.99"), response.getShelfPrice());
        assertEquals(new BigDecimal("1.50"), response.getTaxAmount());
        assertEquals(new BigDecimal("16.49"), response.getPriceIncludingTax());
        assertEquals(1, response.getQuantity());
    }
}
