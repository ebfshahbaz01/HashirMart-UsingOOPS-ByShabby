package com.hashirmart;

import com.hashirmart.discount.FixedDiscount;
import com.hashirmart.discount.PercentageDiscount;
import com.hashirmart.models.ElectronicProduct;
import com.hashirmart.models.FoodProduct;
import com.hashirmart.models.Product;
import com.hashirmart.payment.CashPayment;
import com.hashirmart.payment.CardPayment;
import com.hashirmart.payment.PaymentMethod;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        Product p1 = new FoodProduct("F001", "Milk", 2.5, 2, "2025-11-10");
        Product p2 = new ElectronicProduct("E101", "USB Cable", 5.0, 3, 12);
        Product p3 = new Product("G200", "Notebook", 1.5, 5);

        cart.addItem(p1);
        cart.addItem(p2);
        cart.addItem(p3);

        System.out.println("Cart items:");
        for (Product p : cart.getItems()) {
            System.out.println(" - " + p);
        }

        System.out.printf("Subtotal: $%.2f\n", cart.subtotal());

        // apply percentage discount polymorphically
        cart.setDiscountStrategy(new PercentageDiscount(10));
        System.out.printf("Discount (10%%): $%.2f\n", cart.discountTotal());
        System.out.printf("Total after discount: $%.2f\n", cart.total());

        // try payment with card
        PaymentMethod card = new CardPayment("4111 1111 1111 1111");
        boolean paid = card.pay(cart.total());
        System.out.println("Payment method: " + card.getName() + " => " + (paid ? "SUCCESS" : "FAILED"));

        // try fixed discount and cash
        cart.setDiscountStrategy(new FixedDiscount(2.0));
        System.out.printf("Discount (fixed $2 per line): $%.2f\n", cart.discountTotal());
        System.out.printf("Total after discount: $%.2f\n", cart.total());

        PaymentMethod cash = new CashPayment();
        boolean paidCash = cash.pay(cart.total());
        System.out.println("Payment method: " + cash.getName() + " => " + (paidCash ? "SUCCESS" : "FAILED"));
    }
}
