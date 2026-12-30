package com.hospital.opd.billing;

public class Invoice {
    private final String invoiceNumber;
    private final double consultationFee;
    private final double additionalCharges;

    private Invoice(Builder builder) {
        this.invoiceNumber = builder.invoiceNumber;
        this.consultationFee = builder.consultationFee;
        this.additionalCharges = builder.additionalCharges;
    }

    public double getTotal() {
        return consultationFee + additionalCharges;
    }

    public String getInvoiceNumber() { return invoiceNumber; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String invoiceNumber;
        private double consultationFee;
        private double additionalCharges;

        public Builder invoiceNumber(String value) {
            this.invoiceNumber = value;
            return this;
        }

        public Builder consultationFee(double value) {
            this.consultationFee = value;
            return this;
        }

        public Builder additionalCharges(double value) {
            this.additionalCharges = value;
            return this;
        }

        public Invoice build() {
            if (invoiceNumber == null || invoiceNumber.isBlank()) {
                throw new IllegalStateException("Invoice number is required");
            }
            if (consultationFee < 0 || additionalCharges < 0) {
                throw new IllegalStateException("Charges cannot be negative");
            }
            return new Invoice(this);
        }
    }
}
