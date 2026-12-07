
package com.hospital.opd.strategy;

import org.springframework.stereotype.Component;

@Component("SPECIALIST")
public class SpecialistConsultationFee implements ConsultationFeeStrategy {

    @Override
    public double calculateFee() {
        return 1200.0;
    }
}
