package com.example.salestax.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Item {
    private final String name;
    private final BigDecimal shelfPrice;
    private final boolean isExempt;
    private final boolean isImported;
    private final int quantity;

    public Item(String name, BigDecimal shelfPrice, boolean isExempt, boolean isImported, int quantity) {
        this.name = Objects.requireNonNull(name, "Item name cannot be null");
        this.shelfPrice = Objects.requireNonNull(shelfPrice, "Shelf price cannot be null");
        this.isExempt = isExempt;
        this.isImported = isImported;
        this.quantity = quantity;
        
        if (shelfPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Shelf price cannot be negative");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    public String getName() {
        return name;
    }

    public BigDecimal getShelfPrice() {
        return shelfPrice;
    }

    public boolean isExempt() {
        return isExempt;
    }

    public boolean isImported() {
        return isImported;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return isExempt == item.isExempt &&
                isImported == item.isImported &&
                quantity == item.quantity &&
                Objects.equals(name, item.name) &&
                Objects.equals(shelfPrice, item.shelfPrice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, shelfPrice, isExempt, isImported, quantity);
    }

    @Override
    public String toString() {
        return String.format("Item{name='%s', shelfPrice=%s, isExempt=%s, isImported=%s, quantity=%d}",
                name, shelfPrice, isExempt, isImported, quantity);
    }
}
