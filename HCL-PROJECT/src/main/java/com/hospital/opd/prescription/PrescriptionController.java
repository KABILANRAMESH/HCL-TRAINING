
package com.hospital.opd.prescription;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping
    public PrescriptionItem createPrescription(
            @RequestBody PrescriptionItem prescription) {

        return prescriptionService.createPrescription(prescription);
    }

    @GetMapping
    public List<PrescriptionItem> getAllPrescriptions() {
        return prescriptionService.getAllPrescriptions();
    }

    @GetMapping("/{id}")
    public PrescriptionItem getPrescriptionById(@PathVariable Long id) {
        return prescriptionService.getPrescriptionById(id);
    }

    @GetMapping("/consultation/{consultationId}")
    public List<PrescriptionItem> getByConsultationId(
            @PathVariable Long consultationId) {

        return prescriptionService.getByConsultationId(consultationId);
    }

    @DeleteMapping("/{id}")
    public String deletePrescription(@PathVariable Long id) {

        prescriptionService.deletePrescription(id);

        return "Prescription deleted successfully";
    }
}
