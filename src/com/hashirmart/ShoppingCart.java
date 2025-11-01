package com.hashirmart;

import com.hashirmart.discount.Discount;
import com.hashirmart.models.Product;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple shopping cart demonstrating encapsulation and use of strategies.
 */
public class ShoppingCart {
    private final List<Product> items = new ArrayList<>();
    private Discount discountStrategy; // optional

    public void addItem(Product p) {
        items.add(p);
    }

    public void removeItem(Product p) {
        items.remove(p);
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }

    public void setDiscountStrategy(Discount discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double subtotal() {
        return items.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
    }

    public double discountTotal() {
        if (discountStrategy == null) return 0.0;
        return items.stream().mapToDouble(discountStrategy::apply).sum();
    }

    public double total() {
        return subtotal() - discountTotal();
    }
}
