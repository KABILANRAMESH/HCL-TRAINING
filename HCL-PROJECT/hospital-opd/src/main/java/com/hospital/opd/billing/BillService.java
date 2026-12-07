
package com.hospital.opd.billing;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class BillService {

    private final BillRepository billRepository;
    private final AppointmentRepository appointmentRepository;

    public BillService(
            BillRepository billRepository,
            AppointmentRepository appointmentRepository) {

        this.billRepository = billRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Transactional
    public Bill createBill(Bill bill) {

        if (bill.getAppointment() == null ||
                bill.getAppointment().getId() == null) {
            throw new ConflictException("Appointment ID is required");
        }

        Long appointmentId = bill.getAppointment().getId();

        Appointment appointment = appointmentRepository
                .findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with ID: " + appointmentId));

        if (billRepository.existsByAppointmentId(appointmentId)) {
            throw new ConflictException(
                    "Bill already exists for this appointment");
        }

        if (bill.getAdditionalCharges() < 0) {
            throw new ConflictException(
                    "Additional charges cannot be negative");
        }

        double consultationFee =
                appointment.getDoctor().getConsultationFee();

        bill.setAppointment(appointment);
        bill.setConsultationFee(consultationFee);

        bill.setTotalAmount(
                consultationFee + bill.getAdditionalCharges());

        bill.setInvoiceNumber(
                "INV-" +
                        LocalDateTime.now().format(
                                DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                        "-" +
                        UUID.randomUUID().toString()
                                .substring(0, 6).toUpperCase()
        );

        bill.setPaymentStatus(PaymentStatus.PENDING);
        bill.setBillingDate(LocalDateTime.now());

        return billRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {

        return billRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill not found with ID: " + id));
    }

    public Bill getBillByAppointmentId(Long appointmentId) {

        return billRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill not found for appointment ID: "
                                        + appointmentId));
    }

    @Transactional
    public Bill updatePaymentStatus(
            Long id,
            PaymentStatus paymentStatus,
            String paymentMethod) {

        Bill bill = getBillById(id);

        if (paymentStatus == null) {
            throw new ConflictException("Payment status is required");
        }

        if (paymentStatus == PaymentStatus.PAID &&
                (paymentMethod == null || paymentMethod.isBlank())) {
            throw new ConflictException(
                    "Payment method is required for paid bills");
        }

        bill.setPaymentStatus(paymentStatus);

        if (paymentMethod != null && !paymentMethod.isBlank()) {
            bill.setPaymentMethod(paymentMethod);
        }

        return billRepository.save(bill);
    }
}
