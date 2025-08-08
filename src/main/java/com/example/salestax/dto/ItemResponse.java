package com.example.salestax.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response object containing item details with calculated tax")
public class ItemResponse {
    
    @Schema(description = "Name of the item", example = "music CD")
    private String name;
    
    @Schema(description = "Original shelf price before tax", example = "14.99")
    private BigDecimal shelfPrice;
    
    @Schema(description = "Calculated tax amount", example = "1.50")
    private BigDecimal taxAmount;
    
    @Schema(description = "Total price including tax", example = "16.49")
    private BigDecimal priceIncludingTax;
    
    @Schema(description = "Quantity of the item", example = "1")
    private int quantity;
}
