package com.example.salestax.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class Receipt {
    private final List<ReceiptItem> items;
    private final BigDecimal totalTax;
    private final BigDecimal totalCost;

    public Receipt(List<ReceiptItem> items, BigDecimal totalTax, BigDecimal totalCost) {
        this.items = Objects.requireNonNull(items, "Receipt items cannot be null");
        this.totalTax = Objects.requireNonNull(totalTax, "Total tax cannot be null");
        this.totalCost = Objects.requireNonNull(totalCost, "Total cost cannot be null");
    }

    public List<ReceiptItem> getItems() {
        return items;
    }

    public BigDecimal getTotalTax() {
        return totalTax;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public static class ReceiptItem {
        private final String name;
        private final BigDecimal priceIncludingTax;
        private final int quantity;

        public ReceiptItem(String name, BigDecimal priceIncludingTax, int quantity) {
            this.name = Objects.requireNonNull(name, "Item name cannot be null");
            this.priceIncludingTax = Objects.requireNonNull(priceIncludingTax, "Price including tax cannot be null");
            this.quantity = quantity;
        }

        public String getName() {
            return name;
        }

        public BigDecimal getPriceIncludingTax() {
            return priceIncludingTax;
        }

        public int getQuantity() {
            return quantity;
        }
    }
}
