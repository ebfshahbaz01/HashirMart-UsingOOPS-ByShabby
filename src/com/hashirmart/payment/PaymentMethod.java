package com.hashirmart.payment;

/**n+ * Payment method interface for polymorphism.
 */
public interface PaymentMethod {
    boolean pay(double amount);
    String getName();
}
