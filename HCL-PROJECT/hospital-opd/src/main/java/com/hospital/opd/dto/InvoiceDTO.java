
package com.hospital.opd.dto;

import com.hospital.opd.billing.PaymentStatus;

import java.time.LocalDateTime;

public class InvoiceDTO {

    private final String invoiceNumber;
    private final String patientName;
    private final String doctorName;
    private final String departmentName;
    private final double consultationFee;
    private final double additionalCharges;
    private final double totalAmount;
    private final PaymentStatus paymentStatus;
    private final LocalDateTime billingDate;

    private InvoiceDTO(Builder builder) {

        this.invoiceNumber = builder.invoiceNumber;
        this.patientName = builder.patientName;
        this.doctorName = builder.doctorName;
        this.departmentName = builder.departmentName;
        this.consultationFee = builder.consultationFee;
        this.additionalCharges = builder.additionalCharges;
        this.totalAmount = builder.totalAmount;
        this.paymentStatus = builder.paymentStatus;
        this.billingDate = builder.billingDate;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getAdditionalCharges() {
        return additionalCharges;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public LocalDateTime getBillingDate() {
        return billingDate;
    }

    public static class Builder {

        private String invoiceNumber;
        private String patientName;
        private String doctorName;
        private String departmentName;
        private double consultationFee;
        private double additionalCharges;
        private double totalAmount;
        private PaymentStatus paymentStatus;
        private LocalDateTime billingDate;

        public Builder invoiceNumber(String invoiceNumber) {
            this.invoiceNumber = invoiceNumber;
            return this;
        }

        public Builder patientName(String patientName) {
            this.patientName = patientName;
            return this;
        }

        public Builder doctorName(String doctorName) {
            this.doctorName = doctorName;
            return this;
        }

        public Builder departmentName(String departmentName) {
            this.departmentName = departmentName;
            return this;
        }

        public Builder consultationFee(double consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public Builder additionalCharges(double additionalCharges) {
            this.additionalCharges = additionalCharges;
            return this;
        }

        public Builder totalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public Builder paymentStatus(PaymentStatus paymentStatus) {
            this.paymentStatus = paymentStatus;
            return this;
        }

        public Builder billingDate(LocalDateTime billingDate) {
            this.billingDate = billingDate;
            return this;
        }

        public InvoiceDTO build() {
            return new InvoiceDTO(this);
        }
    }
}
