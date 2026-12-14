
package com.hospital.opd.prescription;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository
        extends JpaRepository<PrescriptionItem, Long> {

    List<PrescriptionItem> findByConsultationId(Long consultationId);
}
