package com.hcl.hospital.controller;

import com.hcl.hospital.service.HospitalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @GetMapping("/api/hospital")
    public String getHospitalDetails() {
        return hospitalService.getHospitalDetails();
    }
}
