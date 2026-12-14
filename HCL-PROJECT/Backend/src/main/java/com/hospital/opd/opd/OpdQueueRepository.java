
package com.hospital.opd.opd;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface OpdQueueRepository
        extends JpaRepository<OpdQueue, Long> {

    boolean existsByAppointmentId(Long appointmentId);

    List<OpdQueue> findByQueueDateOrderByTokenNumberAsc(
            LocalDate queueDate);

    int countByQueueDate(LocalDate queueDate);
}
