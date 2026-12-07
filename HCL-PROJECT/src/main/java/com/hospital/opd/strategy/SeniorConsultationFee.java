
package com.hospital.opd.strategy;

import org.springframework.stereotype.Component;

@Component("SENIOR")
public class SeniorConsultationFee implements ConsultationFeeStrategy {

    @Override
    public double calculateFee() {
        return 800.0;
    }
}
