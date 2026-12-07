
package com.hospital.opd.consultation;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(
            ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    // Create a consultation
    @PostMapping
    public Consultation createConsultation(
            @RequestBody Consultation consultation) {

        return consultationService.createConsultation(consultation);
    }

    // Get all consultations
    @GetMapping
    public List<Consultation> getAllConsultations() {
        return consultationService.getAllConsultations();
    }

    // Get consultation by ID
    @GetMapping("/{id}")
    public Consultation getConsultationById(
            @PathVariable Long id) {

        return consultationService.getConsultationById(id);
    }

    // Get consultation by appointment ID
    @GetMapping("/appointment/{appointmentId}")
    public Consultation getConsultationByAppointmentId(
            @PathVariable Long appointmentId) {

        return consultationService
                .getConsultationByAppointmentId(appointmentId);
    }

    // Complete a consultation
    @PatchMapping("/{id}/complete")
    public Consultation completeConsultation(
            @PathVariable Long id) {

        return consultationService.completeConsultation(id);
    }
}
