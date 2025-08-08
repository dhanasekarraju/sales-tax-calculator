package com.example.salestax.controller;

import com.example.salestax.dto.BasketRequest;
import com.example.salestax.dto.ItemRequest;
import com.example.salestax.dto.ItemResponse;
import com.example.salestax.dto.ReceiptResponse;
import com.example.salestax.mapper.ItemMapper;
import com.example.salestax.mapper.ReceiptMapper;
import com.example.salestax.model.Item;
import com.example.salestax.model.Receipt;
import com.example.salestax.service.CalculationHistoryService;
import com.example.salestax.service.ExampleDataService;
import com.example.salestax.service.ReceiptGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Sales Tax Controller Unit Tests")
class SalesTaxControllerUnitTest {

    @Mock
    private ReceiptGenerator receiptGenerator;

    @Mock
    private ItemMapper itemMapper;

    @Mock
    private ReceiptMapper receiptMapper;

    @Mock
    private SalesTaxController controller;

    @Mock
    private ExampleDataService exampleDataService;

    @Mock
    private CalculationHistoryService historyService;

    @BeforeEach
    void setUp() {
        controller = new SalesTaxController(receiptGenerator, itemMapper, receiptMapper, exampleDataService, historyService);
    }

    @Test
    @DisplayName("Should calculate basket tax successfully")
    void shouldCalculateBasketTaxSuccessfully() {

        ItemRequest itemRequest = new ItemRequest("book", new BigDecimal("12.49"), true, false, 1);
        BasketRequest basketRequest = new BasketRequest(List.of(itemRequest));
        
        Item mockItem = new Item("book", new BigDecimal("12.49"), true, false, 1);
        Receipt mockReceipt = mock(Receipt.class);
        ReceiptResponse mockResponse = new ReceiptResponse();
        
        when(itemMapper.toEntity(any(ItemRequest.class))).thenReturn(mockItem);
        when(receiptGenerator.generateReceipt(any())).thenReturn(mockReceipt);
        when(receiptMapper.toResponse(any(Receipt.class))).thenReturn(mockResponse);

        ResponseEntity<ReceiptResponse> response = controller.calculateBasketTax(basketRequest);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockResponse, response.getBody());
        
        verify(itemMapper).toEntity(itemRequest);
        verify(receiptGenerator).generateReceipt(any());
        verify(receiptMapper).toResponse(mockReceipt);
    }

    @Test
    @DisplayName("Should calculate item tax successfully")
    void shouldCalculateItemTaxSuccessfully() {

        ItemRequest itemRequest = new ItemRequest("music CD", new BigDecimal("14.99"), false, false, 1);
        Item mockItem = new Item("music CD", new BigDecimal("14.99"), false, false, 1);
        ItemResponse mockResponse = new ItemResponse();
        
        when(itemMapper.toEntity(any(ItemRequest.class))).thenReturn(mockItem);
        when(itemMapper.toResponse(any(Item.class))).thenReturn(mockResponse);

        ResponseEntity<ItemResponse> response = controller.calculateItemTax(itemRequest);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(mockResponse, response.getBody());
        
        verify(itemMapper).toEntity(itemRequest);
        verify(itemMapper).toResponse(mockItem);
    }

    @Test
    @DisplayName("Should return health status")
    void shouldReturnHealthStatus() {

        ResponseEntity<String> response = controller.health();

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Sales Tax Calculator API is running", response.getBody());
    }

    @Test
    @DisplayName("Should return examples")
    void shouldReturnExamples() {
        Receipt mockReceipt = mock(Receipt.class);
        ReceiptResponse mockResponse = new ReceiptResponse();
        
        when(receiptGenerator.generateReceipt(any())).thenReturn(mockReceipt);
        when(receiptMapper.toResponse(any(Receipt.class))).thenReturn(mockResponse);

        ResponseEntity<List<ReceiptResponse>> response = controller.getExamples();

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(3, response.getBody().size());
        
        verify(receiptGenerator, times(3)).generateReceipt(any());
        verify(receiptMapper, times(3)).toResponse(any(Receipt.class));
    }
}
