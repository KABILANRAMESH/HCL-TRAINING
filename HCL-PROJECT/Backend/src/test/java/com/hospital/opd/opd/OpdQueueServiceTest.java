
package com.hospital.opd.opd;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.exception.ConflictException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OpdQueueServiceTest {

    @Mock
    private OpdQueueRepository queueRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private OpdQueueService opdQueueService;

    @Test
    void checkInPatient_shouldGenerateTokenSuccessfully() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setAppointmentDate(LocalDate.now());
        appointment.setStatus(AppointmentStatus.BOOKED);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(queueRepository.existsByAppointmentId(1L))
                .thenReturn(false);
        when(queueRepository.countByQueueDate(LocalDate.now()))
                .thenReturn(2);
        when(queueRepository.save(any(OpdQueue.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OpdQueue result = opdQueueService.checkInPatient(1L);

        assertEquals(3, result.getTokenNumber());
        assertEquals(LocalDate.now(), result.getQueueDate());
        assertNotNull(result.getCheckInTime());
        assertEquals(AppointmentStatus.CHECKED_IN, appointment.getStatus());
        assertEquals(3, appointment.getTokenNumber());

        verify(appointmentRepository).save(appointment);
        verify(queueRepository).save(any(OpdQueue.class));
    }

    @Test
    void checkInPatient_shouldRejectCancelledAppointment() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setStatus(AppointmentStatus.CANCELLED);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));

        assertThrows(ConflictException.class,
                () -> opdQueueService.checkInPatient(1L));

        verify(queueRepository, never()).save(any());
    }

    @Test
    void checkInPatient_shouldRejectAlreadyCheckedInPatient() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setStatus(AppointmentStatus.BOOKED);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(queueRepository.existsByAppointmentId(1L))
                .thenReturn(true);

        assertThrows(ConflictException.class,
                () -> opdQueueService.checkInPatient(1L));

        verify(queueRepository, never()).save(any());
    }

    @Test
    void checkInPatient_shouldRejectWrongAppointmentDate() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setAppointmentDate(LocalDate.now().minusDays(1));
        appointment.setStatus(AppointmentStatus.BOOKED);

        when(appointmentRepository.findById(1L))
                .thenReturn(Optional.of(appointment));
        when(queueRepository.existsByAppointmentId(1L))
                .thenReturn(false);

        assertThrows(ConflictException.class,
                () -> opdQueueService.checkInPatient(1L));

        verify(queueRepository, never()).save(any());
    }

    @Test
    void getQueueById_shouldReturnQueueEntry() {
        OpdQueue queue = new OpdQueue();
        queue.setId(1L);
        queue.setTokenNumber(5);

        when(queueRepository.findById(1L))
                .thenReturn(Optional.of(queue));

        OpdQueue result = opdQueueService.getQueueById(1L);

        assertEquals(1L, result.getId());
        assertEquals(5, result.getTokenNumber());
    }
}
