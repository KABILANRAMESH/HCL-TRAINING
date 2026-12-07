
package com.hospital.opd.billing;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.exception.ConflictException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BillServiceTest {

    @Mock
    private BillRepository billRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private BillService billService;

    @Test
    void createBill_shouldCalculateAndSaveBill() {
        Doctor doctor = new Doctor();
        doctor.setConsultationFee(500.0);

        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setDoctor(doctor);

        Bill bill = new Bill();
        bill.setAppointment(appointment);
        bill.setAdditionalCharges(100.0);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(billRepository.existsByAppointmentId(1L))
                .thenReturn(false);
        when(billRepository.save(bill)).thenReturn(bill);

        Bill result = billService.createBill(bill);

        assertEquals(500.0, result.getConsultationFee());
        assertEquals(100.0, result.getAdditionalCharges());
        assertEquals(600.0, result.getTotalAmount());
        assertEquals(PaymentStatus.PENDING, result.getPaymentStatus());
        assertNotNull(result.getInvoiceNumber());
        assertNotNull(result.getBillingDate());

        verify(billRepository).save(bill);
    }

    @Test
    void createBill_shouldRejectMissingAppointmentId() {
        Bill bill = new Bill();

        assertThrows(ConflictException.class,
                () -> billService.createBill(bill));

        verifyNoInteractions(appointmentRepository);
    }

    @Test
    void createBill_shouldRejectDuplicateBill() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);

        Bill bill = new Bill();
        bill.setAppointment(appointment);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(billRepository.existsByAppointmentId(1L))
                .thenReturn(true);

        assertThrows(ConflictException.class,
                () -> billService.createBill(bill));

        verify(billRepository, never()).save(any());
    }

    @Test
    void createBill_shouldRejectNegativeAdditionalCharges() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);

        Bill bill = new Bill();
        bill.setAppointment(appointment);
        bill.setAdditionalCharges(-100.0);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(billRepository.existsByAppointmentId(1L))
                .thenReturn(false);

        assertThrows(ConflictException.class,
                () -> billService.createBill(bill));

        verify(billRepository, never()).save(any());
    }

    @Test
    void updatePaymentStatus_shouldMarkBillAsPaid() {
        Bill bill = new Bill();
        bill.setId(1L);
        bill.setPaymentStatus(PaymentStatus.PENDING);

        when(billRepository.findById(1L))
                .thenReturn(Optional.of(bill));
        when(billRepository.save(bill)).thenReturn(bill);

        Bill result = billService.updatePaymentStatus(
                1L, PaymentStatus.PAID, "UPI");

        assertEquals(PaymentStatus.PAID, result.getPaymentStatus());
        assertEquals("UPI", result.getPaymentMethod());

        verify(billRepository).save(bill);
    }
}
