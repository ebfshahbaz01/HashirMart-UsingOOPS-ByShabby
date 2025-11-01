package com.hashirmart.discount;

import com.hashirmart.models.Product;

/**
 * Discount strategy interface (polymorphism via interface).
 */
public interface Discount {
    /**
     * Calculate discount amount for a product line (price * qty).
     */
    double apply(Product product);
}
