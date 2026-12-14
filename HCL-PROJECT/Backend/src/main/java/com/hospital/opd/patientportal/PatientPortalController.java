
package com.hospital.opd.patientportal;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patient-portal")
public class PatientPortalController {

    private final PatientPortalService patientPortalService;

    public PatientPortalController(
            PatientPortalService patientPortalService
    ) {
        this.patientPortalService = patientPortalService;
    }

    @GetMapping("/profile")
    public PatientProfileResponse getProfile(Authentication authentication) {
        return patientPortalService.getProfile(authentication.getName());
    }

    @GetMapping("/appointments")
    public List<PatientAppointmentResponse> getMyAppointments(
            Authentication authentication
    ) {
        return patientPortalService.getMyAppointments(
                authentication.getName()
        );
    }

    @PostMapping("/appointments")
    public PatientAppointmentResponse bookAppointment(
            Authentication authentication,
            @RequestBody PatientAppointmentRequest request
    ) {
        return patientPortalService.bookAppointment(
                authentication.getName(),
                request
        );
    }

    @PatchMapping("/appointments/{appointmentId}/cancel")
    public PatientAppointmentResponse cancelAppointment(
            Authentication authentication,
            @PathVariable Long appointmentId
    ) {
        return patientPortalService.cancelAppointment(
                authentication.getName(),
                appointmentId
        );
    }
}
