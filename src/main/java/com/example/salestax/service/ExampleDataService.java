package com.example.salestax.service;

import com.example.salestax.dto.ReceiptResponse;
import com.example.salestax.mapper.ReceiptMapper;
import com.example.salestax.model.Receipt;
import com.example.salestax.model.ShoppingBasket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExampleDataService {

    private final ReceiptGenerator receiptGenerator;
    private final ReceiptMapper receiptMapper;

    @Autowired
    public ExampleDataService(ReceiptGenerator receiptGenerator, ReceiptMapper receiptMapper) {
        this.receiptGenerator = receiptGenerator;
        this.receiptMapper = receiptMapper;
    }

    public List<ReceiptResponse> getOriginalProblemExamples() {
        return List.of(
            generateExampleOne(),
            generateExampleTwo(),
            generateExampleThree()
        );
    }

    private ReceiptResponse generateExampleOne() {
        ShoppingBasket basket = ShoppingBasket.builder()
            .addItem("book", 12.49, true, false)
            .addItem("music CD", 14.99, false, false)
            .addItem("chocolate bar", 0.85, true, false)
            .build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);
        return receiptMapper.toResponse(receipt);
    }

    private ReceiptResponse generateExampleTwo() {
        ShoppingBasket basket = ShoppingBasket.builder()
            .addItem("imported box of chocolates", 10.00, true, true)
            .addItem("imported bottle of perfume", 47.50, false, true)
            .build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);
        return receiptMapper.toResponse(receipt);
    }

    private ReceiptResponse generateExampleThree() {
        ShoppingBasket basket = ShoppingBasket.builder()
            .addItem("imported bottle of perfume", 27.99, false, true)
            .addItem("bottle of perfume", 18.99, false, false)
            .addItem("packet of headache pills", 9.75, true, false)
            .addItem("imported box of chocolates", 11.25, true, true)
            .build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);
        return receiptMapper.toResponse(receipt);
    }
}
