package com.example.salestax.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShoppingBasket {
    private final List<Item> items;

    private ShoppingBasket(List<Item> items) {
        this.items = new ArrayList<>(items);
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final List<Item> items = new ArrayList<>();

        public Builder addItem(String name, double shelfPrice, boolean isExempt, boolean isImported) {
            return addItem(name, shelfPrice, isExempt, isImported, 1);
        }

        public Builder addItem(String name, double shelfPrice, boolean isExempt, boolean isImported, int quantity) {
            items.add(new Item(name, BigDecimal.valueOf(shelfPrice), isExempt, isImported, quantity));
            return this;
        }

        public ShoppingBasket build() {
            return new ShoppingBasket(items);
        }
    }
}
