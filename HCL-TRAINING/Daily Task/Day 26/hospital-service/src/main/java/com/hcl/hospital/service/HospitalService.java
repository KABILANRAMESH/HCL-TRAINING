package com.hcl.hospital.service;

import com.hcl.hospital.config.HospitalProperties;
import org.springframework.stereotype.Service;

@Service
public class HospitalService {

    private final HospitalProperties hospitalProperties;

    public HospitalService(HospitalProperties hospitalProperties) {
        this.hospitalProperties = hospitalProperties;
    }

    public String getHospitalDetails() {
        return "Hospital: " + hospitalProperties.getName()
                + ", City: " + hospitalProperties.getCity()
                + ", Maximum appointments: " + hospitalProperties.getMaxAppointments();
    }
}
