package com.hospital.opd;

import com.hospital.opd.appointment.*;
import com.hospital.opd.notification.*;
import com.hospital.opd.payment.*;
import com.hospital.opd.adapter.*;
import com.hospital.opd.billing.Invoice;

public class Main {
    public static void main(String[] args) {
        // Strategy + constructor injection + repository + SRP refactoring.
        NotificationService notificationService =
                new NotificationService(new EmailNotificationStrategy());

        AppointmentService appointmentService = new AppointmentService(
                new AppointmentValidator(),
                new InMemoryAppointmentRepository(),
                notificationService
        );

        appointmentService.bookAppointment(
                new Appointment("Kabilan", "kabilan@example.com")
        );

        // Factory pattern.
        PaymentStrategy payment = PaymentFactory.create("UPI");
        payment.pay(900.0);

        // Adapter pattern.
        NotificationStrategy smsAdapter =
                new SmsAdapter(new ExternalSmsGateway());
        smsAdapter.send("9876543210", "Appointment reminder");

        // Builder pattern.
        Invoice invoice = Invoice.builder()
                .invoiceNumber("INV001")
                .consultationFee(800.0)
                .additionalCharges(100.0)
                .build();
        System.out.println("Invoice " + invoice.getInvoiceNumber()
                + " total: Rs. " + invoice.getTotal());
    }
}
