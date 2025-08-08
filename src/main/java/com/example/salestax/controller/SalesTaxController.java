package com.example.salestax.controller;

import com.example.salestax.dto.BasketRequest;
import com.example.salestax.dto.ItemRequest;
import com.example.salestax.dto.ItemResponse;
import com.example.salestax.dto.ReceiptResponse;
import com.example.salestax.mapper.ItemMapper;
import com.example.salestax.mapper.ReceiptMapper;
import com.example.salestax.model.Item;
import com.example.salestax.model.Receipt;
import com.example.salestax.model.ShoppingBasket;
import com.example.salestax.service.CalculationHistoryService;
import com.example.salestax.service.ExampleDataService;
import com.example.salestax.service.ReceiptGenerator;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/sales-tax")
@CrossOrigin(origins = "*")
@Tag(name = "Sales Tax Calculator", description = "APIs for calculating sales tax on items and shopping baskets")
public class SalesTaxController {

    private final ReceiptGenerator receiptGenerator;
    private final ItemMapper itemMapper;
    private final ReceiptMapper receiptMapper;
    private final ExampleDataService exampleDataService;
    private final CalculationHistoryService historyService;

    @Autowired
    public SalesTaxController(ReceiptGenerator receiptGenerator, 
                             ItemMapper itemMapper, 
                             ReceiptMapper receiptMapper,
                             ExampleDataService exampleDataService,
                             CalculationHistoryService historyService) {
        this.receiptGenerator = receiptGenerator;
        this.itemMapper = itemMapper;
        this.receiptMapper = receiptMapper;
        this.exampleDataService = exampleDataService;
        this.historyService = historyService;
    }

    @PostMapping("/baskets/calculate")
    @Operation(
        summary = "Calculate tax for shopping basket",
        description = "Calculates the total tax and cost for a shopping basket containing multiple items. " +
                     "Applies basic sales tax (10%) to non-exempt items and import duty (5%) to imported items.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Shopping basket with items to calculate tax for",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BasketRequest.class),
                examples = {
                    @ExampleObject(
                        name = "Basic Example",
                        summary = "Mixed basket with exempt and taxable items",
                        value = """
                            {
                              "items": [
                                {
                                  "name": "book",
                                  "shelfPrice": 12.49,
                                  "exempt": true,
                                  "imported": false,
                                  "quantity": 1
                                },
                                {
                                  "name": "music CD",
                                  "shelfPrice": 14.99,
                                  "exempt": false,
                                  "imported": false,
                                  "quantity": 1
                                },
                                {
                                  "name": "chocolate bar",
                                  "shelfPrice": 0.85,
                                  "exempt": true,
                                  "imported": false,
                                  "quantity": 1
                                }
                              ]
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "Imported Items",
                        summary = "Basket with imported items",
                        value = """
                            {
                              "items": [
                                {
                                  "name": "imported box of chocolates",
                                  "shelfPrice": 10.00,
                                  "exempt": true,
                                  "imported": true,
                                  "quantity": 1
                                },
                                {
                                  "name": "imported bottle of perfume",
                                  "shelfPrice": 47.50,
                                  "exempt": false,
                                  "imported": true,
                                  "quantity": 1
                                }
                              ]
                            }
                            """
                    )
                }
            )
        )
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Tax calculation successful",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ReceiptResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid request data",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(type = "string", example = "Invalid request data")
            )
        )
    })
    public ResponseEntity<ReceiptResponse> calculateBasketTax(@Valid @RequestBody BasketRequest request) {

        List<Item> items = request.getItems().stream()
            .map(itemMapper::toEntity)
            .toList();

        ShoppingBasket.Builder basketBuilder = ShoppingBasket.builder();
        for (Item item : items) {
            basketBuilder.addItem(item.getName(), item.getShelfPrice().doubleValue(), 
                                item.isExempt(), item.isImported(), item.getQuantity());
        }
        ShoppingBasket basket = basketBuilder.build();

        Receipt receipt = receiptGenerator.generateReceipt(basket);

        ReceiptResponse response = receiptMapper.toResponse(receipt);

        historyService.saveCalculation(request, receipt.getTotalTax(), receipt.getTotalCost(), "BASKET");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/items/calculate")
    @Operation(
        summary = "Calculate tax for single item",
        description = "Calculates the tax amount and total price including tax for a single item. " +
                     "Useful for getting detailed tax breakdown for individual products.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Item details for tax calculation",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ItemRequest.class),
                examples = {
                    @ExampleObject(
                        name = "Regular Item",
                        summary = "Non-exempt, non-imported item",
                        value = """
                            {
                              "name": "music CD",
                              "shelfPrice": 14.99,
                              "exempt": false,
                              "imported": false,
                              "quantity": 1
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "Imported Item",
                        summary = "Imported perfume with both taxes",
                        value = """
                            {
                              "name": "imported bottle of perfume",
                              "shelfPrice": 47.50,
                              "exempt": false,
                              "imported": true,
                              "quantity": 1
                            }
                            """
                    ),
                    @ExampleObject(
                        name = "Exempt Item",
                        summary = "Tax-exempt book",
                        value = """
                            {
                              "name": "book",
                              "shelfPrice": 12.49,
                              "exempt": true,
                              "imported": false,
                              "quantity": 1
                            }
                            """
                    )
                }
            )
        )
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Tax calculation successful",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ItemResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid item data",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(type = "string", example = "Invalid item data")
            )
        )
    })
    public ResponseEntity<ItemResponse> calculateItemTax(@Valid @RequestBody ItemRequest request) {
        Item item = itemMapper.toEntity(request);
        ItemResponse response = itemMapper.toResponse(item);

        historyService.saveCalculation(request, response.getTaxAmount(), response.getPriceIncludingTax(), "ITEM");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    @Operation(
        summary = "Health check",
        description = "Returns the health status of the Sales Tax Calculator API"
    )
    @ApiResponse(
        responseCode = "200",
        description = "API is healthy and running",
        content = @Content(
            mediaType = "text/plain",
            schema = @Schema(type = "string", example = "Sales Tax Calculator API is running")
        )
    )
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Sales Tax Calculator API is running");
    }

    @GetMapping("/examples")
    @Operation(
        summary = "Get example calculations",
        description = "Returns the three example calculations from the original problem statement. " +
                     "These examples demonstrate the tax calculation rules and expected outputs."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Example calculations retrieved successfully",
        content = @Content(
            mediaType = "application/json",
            schema = @Schema(implementation = ReceiptResponse.class)
        )
    )
    public ResponseEntity<List<ReceiptResponse>> getExamples() {
        List<ReceiptResponse> examples = exampleDataService.getOriginalProblemExamples();
        return ResponseEntity.ok(examples);
    }
}
