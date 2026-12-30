package com.hospital.opd.payment;

public class PaymentFactory {
    public static PaymentStrategy create(String type) {
        if ("UPI".equalsIgnoreCase(type)) return new UpiPaymentStrategy();
        if ("CASH".equalsIgnoreCase(type)) return new CashPaymentStrategy();
        throw new IllegalArgumentException("Unsupported payment type: " + type);
    }
}
