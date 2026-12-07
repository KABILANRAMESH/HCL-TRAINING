
package com.hospital.opd.strategy;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ConsultationFeeFactory {

    private final Map<String, ConsultationFeeStrategy> strategies;

    public ConsultationFeeFactory(
            Map<String, ConsultationFeeStrategy> strategies) {

        this.strategies = strategies;
    }

    public ConsultationFeeStrategy getStrategy(String doctorGrade) {

        if (doctorGrade == null || doctorGrade.isBlank()) {
            throw new IllegalArgumentException(
                    "Doctor grade is required");
        }

        ConsultationFeeStrategy strategy =
                strategies.get(doctorGrade.toUpperCase());

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Invalid doctor grade: " + doctorGrade);
        }

        return strategy;
    }
}
