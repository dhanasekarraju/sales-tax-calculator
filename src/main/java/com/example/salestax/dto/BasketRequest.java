package com.example.salestax.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BasketRequest {
    
    @NotEmpty(message = "Basket must contain at least one item")
    @Valid
    private List<ItemRequest> items;
}
