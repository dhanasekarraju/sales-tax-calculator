package com.example.salestax.mapper;

import com.example.salestax.dto.ReceiptResponse;
import com.example.salestax.model.Receipt;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ReceiptMapper {

    public ReceiptResponse toResponse(Receipt receipt) {
        var receiptItems = receipt.getItems().stream()
            .map(item -> new ReceiptResponse.ReceiptItemResponse(
                item.getName(),
                item.getPriceIncludingTax(),
                item.getQuantity()
            ))
            .collect(Collectors.toList());

        return new ReceiptResponse(receiptItems, receipt.getTotalTax(), receipt.getTotalCost());
    }
}
