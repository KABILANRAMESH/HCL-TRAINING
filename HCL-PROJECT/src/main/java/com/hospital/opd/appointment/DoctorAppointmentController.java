
package com.hospital.opd.appointment;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors/me/appointments")
public class DoctorAppointmentController {

    private final DoctorAppointmentService doctorAppointmentService;

    public DoctorAppointmentController(
            DoctorAppointmentService doctorAppointmentService) {

        this.doctorAppointmentService = doctorAppointmentService;
    }

    @GetMapping
    public List<DoctorAppointmentDTO> getMyAppointments(
            Authentication authentication,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        String email = authentication.getName();

        return doctorAppointmentService.getMyAppointments(
                email, date);
    }
}
