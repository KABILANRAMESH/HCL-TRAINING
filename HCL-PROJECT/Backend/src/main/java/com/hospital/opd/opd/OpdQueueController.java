
package com.hospital.opd.opd;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/opd")
public class OpdQueueController {

    private final OpdQueueService queueService;

    public OpdQueueController(OpdQueueService queueService) {
        this.queueService = queueService;
    }

    // Check in a patient using appointment ID
    @PostMapping("/check-in/{appointmentId}")
    public OpdQueue checkInPatient(
            @PathVariable Long appointmentId) {

        return queueService.checkInPatient(appointmentId);
    }

    // Get today's OPD queue
    @GetMapping("/queue")
    public List<OpdQueue> getTodayQueue() {
        return queueService.getTodayQueue();
    }

    // Get OPD queue by date
    @GetMapping("/queue/date/{date}")
    public List<OpdQueue> getQueueByDate(
            @PathVariable LocalDate date) {

        return queueService.getQueueByDate(date);
    }

    // Get queue entry by ID
    @GetMapping("/queue/{id}")
    public OpdQueue getQueueById(@PathVariable Long id) {
        return queueService.getQueueById(id);
    }
}
