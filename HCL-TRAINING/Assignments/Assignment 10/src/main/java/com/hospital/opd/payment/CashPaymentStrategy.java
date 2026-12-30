package com.hospital.opd.payment;

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using cash.");
    }
}
