
package com.hospital.opd.report;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // Daily OPD footfall report
    @GetMapping("/footfall")
    public Map<String, Object> getDailyFootfall(
            @RequestParam LocalDate date) {

        return reportService.getDailyFootfall(date);
    }

    // Department-wise appointment report
    @GetMapping("/department-load")
    public Map<String, Long> getDepartmentLoad(
            @RequestParam LocalDate date) {

        return reportService.getDepartmentLoad(date);
    }

    // Doctor-wise appointment report
    @GetMapping("/doctor-load")
    public Map<String, Long> getDoctorLoad(
            @RequestParam LocalDate date) {

        return reportService.getDoctorLoad(date);
    }
}
