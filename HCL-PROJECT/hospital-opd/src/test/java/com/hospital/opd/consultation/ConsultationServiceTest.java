
package com.hospital.opd.consultation;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.appointment.Appointment;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsultationServiceTest {

    @Mock
    private ConsultationRepository consultationRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private ConsultationService consultationService;

    @Test
    void createConsultation_shouldSaveSuccessfully() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setStatus(AppointmentStatus.CHECKED_IN);

        Consultation consultation = new Consultation();
        consultation.setAppointment(appointment);
        consultation.setDiagnosis("Fever");

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(consultationRepository.existsByAppointmentId(1L))
                .thenReturn(false);
        when(consultationRepository.save(consultation))
                .thenReturn(consultation);

        Consultation result =
                consultationService.createConsultation(consultation);

        assertNotNull(result.getConsultationDateTime());
        assertEquals(AppointmentStatus.IN_CONSULTATION,
                appointment.getStatus());

        verify(appointmentRepository).save(appointment);
        verify(consultationRepository).save(consultation);
    }

    @Test
    void createConsultation_shouldRejectMissingAppointmentId() {
        Consultation consultation = new Consultation();

        assertThrows(ConflictException.class,
                () -> consultationService.createConsultation(consultation));

        verifyNoInteractions(appointmentRepository);
    }

    @Test
    void createConsultation_shouldRejectAppointmentNotCheckedIn() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setStatus(AppointmentStatus.BOOKED);

        Consultation consultation = new Consultation();
        consultation.setAppointment(appointment);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));

        assertThrows(ConflictException.class,
                () -> consultationService.createConsultation(consultation));

        verify(consultationRepository, never()).save(any());
    }

    @Test
    void createConsultation_shouldRejectDuplicateConsultation() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setStatus(AppointmentStatus.CHECKED_IN);

        Consultation consultation = new Consultation();
        consultation.setAppointment(appointment);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(consultationRepository.existsByAppointmentId(1L))
                .thenReturn(true);

        assertThrows(ConflictException.class,
                () -> consultationService.createConsultation(consultation));

        verify(consultationRepository, never()).save(any());
    }

    @Test
    void completeConsultation_shouldUpdateAppointmentStatus() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setStatus(AppointmentStatus.IN_CONSULTATION);

        Consultation consultation = new Consultation();
        consultation.setId(1L);
        consultation.setAppointment(appointment);

        when(consultationRepository.findById(1L))
                .thenReturn(Optional.of(consultation));

        Consultation result =
                consultationService.completeConsultation(1L);

        assertEquals(AppointmentStatus.COMPLETED,
                appointment.getStatus());
        assertEquals(consultation, result);

        verify(appointmentRepository).save(appointment);
    }
}
