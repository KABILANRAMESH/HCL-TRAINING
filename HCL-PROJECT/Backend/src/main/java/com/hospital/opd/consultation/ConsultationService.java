
package com.hospital.opd.consultation;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final AppointmentRepository appointmentRepository;

    public ConsultationService(
            ConsultationRepository consultationRepository,
            AppointmentRepository appointmentRepository) {

        this.consultationRepository = consultationRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // Create a consultation
    @Transactional
    public Consultation createConsultation(Consultation consultation) {

        if (consultation.getAppointment() == null ||
                consultation.getAppointment().getId() == null) {
            throw new ConflictException("Appointment ID is required");
        }

        Long appointmentId = consultation.getAppointment().getId();

        Appointment appointment = appointmentRepository
                .findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found with ID: " + appointmentId));

        if (appointment.getStatus() != AppointmentStatus.CHECKED_IN) {
            throw new ConflictException(
                    "Patient must be checked in before consultation!");
        }

        if (consultationRepository.existsByAppointmentId(appointmentId)) {
            throw new ConflictException(
                    "Consultation already exists for this appointment!");
        }

        appointment.setStatus(AppointmentStatus.IN_CONSULTATION);

        consultation.setAppointment(appointment);
        consultation.setConsultationDateTime(LocalDateTime.now());

        appointmentRepository.save(appointment);

        return consultationRepository.save(consultation);
    }

    // Get all consultations
    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    // Get consultation by ID
    public Consultation getConsultationById(Long id) {

        return consultationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Consultation not found with ID: " + id));
    }

    // Get consultation by appointment ID
    public Consultation getConsultationByAppointmentId(Long appointmentId) {

        return consultationRepository
                .findByAppointmentId(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Consultation not found for appointment ID: "
                                        + appointmentId));
    }

    // Complete a consultation
    @Transactional
    public Consultation completeConsultation(Long id) {

        Consultation consultation = getConsultationById(id);

        Appointment appointment = consultation.getAppointment();

        if (appointment.getStatus() != AppointmentStatus.IN_CONSULTATION) {
            throw new ConflictException(
                    "Appointment is not currently in consultation!");
        }

        appointment.setStatus(AppointmentStatus.COMPLETED);

        appointmentRepository.save(appointment);

        return consultation;
    }
}
