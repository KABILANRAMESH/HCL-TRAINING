
package com.hospital.opd.appointment;

import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.doctor.DoctorRepository;
import com.hospital.opd.patient.Patient;
import com.hospital.opd.patient.PatientRepository;
import com.hospital.opd.exception.ConflictException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private PatientRepository patientRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    private Patient patient;
    private Doctor doctor;
    private Appointment appointment;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);

        doctor = new Doctor();
        doctor.setId(1L);

        appointment = new Appointment(
                patient,
                doctor,
                LocalDate.now().plusDays(1),
                LocalTime.of(10, 0)
        );
    }

    // Test 1: Book appointment successfully
    @Test
    void bookAppointment_shouldSaveAppointment() {

        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(patient));

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        when(appointmentRepository
                .existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                        1L,
                        appointment.getAppointmentDate(),
                        appointment.getAppointmentTime(),
                        AppointmentStatus.CANCELLED
                )).thenReturn(false);

        when(appointmentRepository.save(appointment))
                .thenReturn(appointment);

        Appointment result =
                appointmentService.bookAppointment(appointment);

        assertNotNull(result);
        assertEquals(AppointmentStatus.BOOKED, result.getStatus());

        verify(appointmentRepository).save(appointment);
    }

    // Test 2: Reject appointment in the past
    @Test
    void bookAppointment_shouldRejectPastDate() {

        appointment.setAppointmentDate(LocalDate.now().minusDays(1));

        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(patient));

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        assertThrows(
                ConflictException.class,
                () -> appointmentService.bookAppointment(appointment)
        );

        verify(appointmentRepository, never())
                .save(any(Appointment.class));
    }

    // Test 3: Reject already-booked slot
    @Test
    void bookAppointment_shouldRejectDuplicateSlot() {

        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(patient));

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        when(appointmentRepository
                .existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                        1L,
                        appointment.getAppointmentDate(),
                        appointment.getAppointmentTime(),
                        AppointmentStatus.CANCELLED
                )).thenReturn(true);

        assertThrows(
                ConflictException.class,
                () -> appointmentService.bookAppointment(appointment)
        );

        verify(appointmentRepository, never())
                .save(any(Appointment.class));
    }

    // Test 4: Get appointment by ID
    @Test
    void getAppointmentById_shouldReturnAppointment() {

        appointment.setId(1L);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));

        Appointment result =
                appointmentService.getAppointmentById(1L);

        assertEquals(1L, result.getId());
    }

    // Test 5: Cancel appointment
    @Test
    void cancelAppointment_shouldChangeStatusToCancelled() {

        appointment.setId(1L);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));

        when(appointmentRepository.save(appointment))
                .thenReturn(appointment);

        Appointment result =
                appointmentService.cancelAppointment(1L);

        assertEquals(
                AppointmentStatus.CANCELLED,
                result.getStatus()
        );

        verify(appointmentRepository).save(appointment);
    }
}
