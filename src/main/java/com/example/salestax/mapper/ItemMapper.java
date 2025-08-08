package com.example.salestax.mapper;

import com.example.salestax.dto.ItemRequest;
import com.example.salestax.dto.ItemResponse;
import com.example.salestax.model.Item;
import com.example.salestax.service.TaxCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ItemMapper {
    
    private final TaxCalculator taxCalculator;

    @Autowired
    public ItemMapper(TaxCalculator taxCalculator) {
        this.taxCalculator = taxCalculator;
    }

    public Item toEntity(ItemRequest request) {
        return new Item(
            request.getName(),
            request.getShelfPrice(),
            request.isExempt(),
            request.isImported(),
            request.getQuantity()
        );
    }

    public ItemResponse toResponse(Item item) {
        BigDecimal taxAmount = taxCalculator.calculateTax(item);
        BigDecimal priceIncludingTax = taxCalculator.calculatePriceIncludingTax(item);
        
        return new ItemResponse(
            item.getName(),
            item.getShelfPrice(),
            taxAmount,
            priceIncludingTax,
            item.getQuantity()
        );
    }
}
