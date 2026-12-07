
package com.hospital.opd.strategy;

import org.springframework.stereotype.Component;

@Component("GENERAL")
public class GeneralConsultationFee implements ConsultationFeeStrategy {

    @Override
    public double calculateFee() {
        return 500.0;
    }
}
