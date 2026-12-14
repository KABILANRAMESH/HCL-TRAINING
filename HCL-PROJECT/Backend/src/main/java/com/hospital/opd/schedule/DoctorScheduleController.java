
package com.hospital.opd.schedule;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/schedules")
public class DoctorScheduleController {

    private final DoctorScheduleService scheduleService;

    public DoctorScheduleController(
            DoctorScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    // Create a new doctor schedule
    @PostMapping
    public DoctorSchedule createSchedule(
            @RequestBody DoctorSchedule schedule) {
        return scheduleService.createSchedule(schedule);
    }

    // Get all schedules
    @GetMapping
    public List<DoctorSchedule> getAllSchedules() {
        return scheduleService.getAllSchedules();
    }

    // Get schedules by doctor ID
    @GetMapping("/doctor/{doctorId}")
    public List<DoctorSchedule> getSchedulesByDoctorId(
            @PathVariable Long doctorId) {
        return scheduleService.getSchedulesByDoctorId(doctorId);
    }

    // Delete a schedule
    @DeleteMapping("/{id}")
    public String deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);

        return "Doctor schedule deleted successfully with ID: " + id;
    }
}
