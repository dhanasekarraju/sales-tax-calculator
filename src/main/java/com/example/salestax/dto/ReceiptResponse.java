package com.example.salestax.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response object containing receipt details with calculated taxes and totals")
public class ReceiptResponse {
    
    @Schema(description = "List of items in the receipt with prices including tax")
    private List<ReceiptItemResponse> items;
    
    @Schema(description = "Total tax amount for all items", example = "1.50")
    private BigDecimal totalTax;
    
    @Schema(description = "Total cost including all taxes", example = "29.83")
    private BigDecimal totalCost;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Individual item in the receipt")
    public static class ReceiptItemResponse {
        
        @Schema(description = "Name of the item", example = "music CD")
        private String name;
        
        @Schema(description = "Price including tax", example = "16.49")
        private BigDecimal priceIncludingTax;
        
        @Schema(description = "Quantity of the item", example = "1")
        private int quantity;
    }
}
