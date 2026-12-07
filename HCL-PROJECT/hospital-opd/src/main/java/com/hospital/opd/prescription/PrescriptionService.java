
package com.hospital.opd.prescription;

import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.consultation.Consultation;
import com.hospital.opd.consultation.ConsultationRepository;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final ConsultationRepository consultationRepository;

    public PrescriptionService(
            PrescriptionRepository prescriptionRepository,
            ConsultationRepository consultationRepository) {

        this.prescriptionRepository = prescriptionRepository;
        this.consultationRepository = consultationRepository;
    }

    @Transactional
    public PrescriptionItem createPrescription(PrescriptionItem prescription) {

        if (prescription.getConsultation() == null ||
                prescription.getConsultation().getId() == null) {
            throw new ConflictException("Consultation ID is required");
        }

        Long consultationId = prescription.getConsultation().getId();

        Consultation consultation = consultationRepository
                .findById(consultationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Consultation not found with ID: " + consultationId));

        if (consultation.getAppointment().getStatus()
                != AppointmentStatus.IN_CONSULTATION) {
            throw new ConflictException(
                    "Prescription can only be added during consultation");
        }

        prescription.setConsultation(consultation);

        return prescriptionRepository.save(prescription);
    }

    public List<PrescriptionItem> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    public PrescriptionItem getPrescriptionById(Long id) {

        return prescriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Prescription not found with ID: " + id));
    }

    public List<PrescriptionItem> getByConsultationId(Long consultationId) {

        if (!consultationRepository.existsById(consultationId)) {
            throw new ResourceNotFoundException(
                    "Consultation not found with ID: " + consultationId);
        }

        return prescriptionRepository.findByConsultationId(consultationId);
    }

    public void deletePrescription(Long id) {

        PrescriptionItem prescription = getPrescriptionById(id);

        prescriptionRepository.delete(prescription);
    }
}
