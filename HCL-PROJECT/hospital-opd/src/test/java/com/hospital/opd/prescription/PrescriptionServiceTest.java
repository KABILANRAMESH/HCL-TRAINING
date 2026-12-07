
package com.hospital.opd.prescription;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.consultation.Consultation;
import com.hospital.opd.consultation.ConsultationRepository;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PrescriptionServiceTest {

    @Mock
    private PrescriptionRepository prescriptionRepository;

    @Mock
    private ConsultationRepository consultationRepository;

    @InjectMocks
    private PrescriptionService prescriptionService;

    @Test
    void createPrescription_shouldSaveSuccessfully() {
        Appointment appointment = new Appointment();
        appointment.setStatus(AppointmentStatus.IN_CONSULTATION);

        Consultation consultation = new Consultation();
        consultation.setId(1L);
        consultation.setAppointment(appointment);

        PrescriptionItem prescription = new PrescriptionItem();
        prescription.setConsultation(consultation);
        prescription.setMedicineName("Paracetamol");
        prescription.setDosage("500 mg");

        when(consultationRepository.findById(1L))
                .thenReturn(Optional.of(consultation));
        when(prescriptionRepository.save(prescription))
                .thenReturn(prescription);

        PrescriptionItem result =
                prescriptionService.createPrescription(prescription);

        assertEquals("Paracetamol", result.getMedicineName());
        assertEquals("500 mg", result.getDosage());
        assertEquals(consultation, result.getConsultation());

        verify(prescriptionRepository).save(prescription);
    }

    @Test
    void createPrescription_shouldRejectMissingConsultationId() {
        PrescriptionItem prescription = new PrescriptionItem();

        assertThrows(ConflictException.class,
                () -> prescriptionService.createPrescription(prescription));

        verifyNoInteractions(consultationRepository);
    }

    @Test
    void createPrescription_shouldRejectWhenNotInConsultation() {
        Appointment appointment = new Appointment();
        appointment.setStatus(AppointmentStatus.COMPLETED);

        Consultation consultation = new Consultation();
        consultation.setId(1L);
        consultation.setAppointment(appointment);

        PrescriptionItem prescription = new PrescriptionItem();
        prescription.setConsultation(consultation);

        when(consultationRepository.findById(1L))
                .thenReturn(Optional.of(consultation));

        assertThrows(ConflictException.class,
                () -> prescriptionService.createPrescription(prescription));

        verify(prescriptionRepository, never()).save(any());
    }

    @Test
    void getPrescriptionById_shouldReturnPrescription() {
        PrescriptionItem prescription = new PrescriptionItem();
        prescription.setId(1L);
        prescription.setMedicineName("Paracetamol");

        when(prescriptionRepository.findById(1L))
                .thenReturn(Optional.of(prescription));

        PrescriptionItem result =
                prescriptionService.getPrescriptionById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Paracetamol", result.getMedicineName());
    }

    @Test
    void deletePrescription_shouldDeleteExistingPrescription() {
        PrescriptionItem prescription = new PrescriptionItem();
        prescription.setId(1L);

        when(prescriptionRepository.findById(1L))
                .thenReturn(Optional.of(prescription));

        prescriptionService.deletePrescription(1L);

        verify(prescriptionRepository).delete(prescription);
    }
}
