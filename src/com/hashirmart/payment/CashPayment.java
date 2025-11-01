package com.hashirmart.payment;

public class CashPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        System.out.printf("Accepting cash payment for $%.2f\n", amount);
        return true; // always accept cash in this demo
    }

    @Override
    public String getName() {
        return "Cash";
    }
}
