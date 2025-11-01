package com.hashirmart.models;

/**
 * Food product extends Product to show inheritance.
 */
public class FoodProduct extends Product {
    private String expiryDate; // simple string to keep example small

    public FoodProduct(String id, String name, double price, int quantity, String expiryDate) {
        super(id, name, price, quantity);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [exp=%s]", expiryDate);
    }
}
