
package com.hospital.opd.availability;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/v1/availability")
public class DoctorAvailabilityController {

    private final DoctorAvailabilityService availabilityService;

    public DoctorAvailabilityController(
            DoctorAvailabilityService availabilityService) {

        this.availabilityService = availabilityService;
    }

    @GetMapping
    public CompletableFuture<List<DoctorAvailabilityDTO>>
    checkAvailability(
            @RequestParam LocalDate date,
            @RequestParam LocalTime time) {

        return availabilityService.checkAvailability(date, time);
    }
}
