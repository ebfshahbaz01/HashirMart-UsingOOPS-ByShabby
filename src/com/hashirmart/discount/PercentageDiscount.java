package com.hashirmart.discount;

import com.hashirmart.models.Product;

public class PercentageDiscount implements Discount {
    private double percent; // 0-100

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double apply(Product product) {
        double lineTotal = product.getPrice() * product.getQuantity();
        return lineTotal * (percent / 100.0);
    }
}
