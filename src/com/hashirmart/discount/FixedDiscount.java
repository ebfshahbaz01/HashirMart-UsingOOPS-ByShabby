package com.hashirmart.discount;

import com.hashirmart.models.Product;

public class FixedDiscount implements Discount {
    private double amount; // fixed amount per product line

    public FixedDiscount(double amount) {
        this.amount = amount;
    }

    @Override
    public double apply(Product product) {
        // discount cannot exceed line total
        double lineTotal = product.getPrice() * product.getQuantity();
        return Math.min(amount, lineTotal);
    }
}
