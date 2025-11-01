package com.hashirmart.payment;

public class CardPayment implements PaymentMethod {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        // In example, we just simulate card payment success when card number length > 10
        System.out.printf("Processing card payment %s for $%.2f\n", mask(cardNumber), amount);
        return cardNumber != null && cardNumber.replaceAll("\\s+", "").length() > 10;
    }

    @Override
    public String getName() {
        return "Card";
    }

    private String mask(String num) {
        if (num == null) return "****";
        String s = num.replaceAll("\\s+", "");
        if (s.length() <= 4) return "****";
        return "**** **** **** " + s.substring(s.length() - 4);
    }
}
