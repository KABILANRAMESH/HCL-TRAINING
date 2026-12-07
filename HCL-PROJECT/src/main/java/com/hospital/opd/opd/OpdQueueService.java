
package com.hospital.opd.opd;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OpdQueueService {

    private final OpdQueueRepository queueRepository;
    private final AppointmentRepository appointmentRepository;

    public OpdQueueService(
            OpdQueueRepository queueRepository,
            AppointmentRepository appointmentRepository) {

        this.queueRepository = queueRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // Check in a patient and generate an OPD token
    @Transactional
    public OpdQueue checkInPatient(Long appointmentId) {

        Appointment appointment = appointmentRepository
                .findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with ID: " + appointmentId));

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new ConflictException(
                    "Cannot check in a cancelled appointment!");
        }

        if (queueRepository.existsByAppointmentId(appointmentId)) {
            throw new ConflictException(
                    "Patient is already checked in!");
        }

        LocalDate today = LocalDate.now();

        if (!appointment.getAppointmentDate().equals(today)) {
            throw new ConflictException(
                    "Patient can only check in on the appointment date!");
        }

        int tokenNumber = queueRepository.countByQueueDate(today) + 1;

        OpdQueue queue = new OpdQueue();

        queue.setAppointment(appointment);
        queue.setTokenNumber(tokenNumber);
        queue.setQueueDate(today);
        queue.setCheckInTime(LocalDateTime.now());

        appointment.setTokenNumber(tokenNumber);
        appointment.setStatus(AppointmentStatus.CHECKED_IN);

        appointmentRepository.save(appointment);

        return queueRepository.save(queue);
    }

    // Get today's OPD queue
    public List<OpdQueue> getTodayQueue() {
        return queueRepository.findByQueueDateOrderByTokenNumberAsc(
                LocalDate.now());
    }

    // Get queue for a particular date
    public List<OpdQueue> getQueueByDate(LocalDate date) {
        return queueRepository.findByQueueDateOrderByTokenNumberAsc(date);
    }

    // Get queue entry by ID
    public OpdQueue getQueueById(Long id) {

        return queueRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Queue entry not found with ID: " + id));
    }
}
