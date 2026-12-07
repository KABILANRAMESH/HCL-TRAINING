
package com.hospital.opd.schedule;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorScheduleRepository
        extends JpaRepository<DoctorSchedule, Long> {

    List<DoctorSchedule> findByDoctorId(Long doctorId);

    List<DoctorSchedule> findByDoctorIdAndWorkingDay(
            Long doctorId,
            java.time.DayOfWeek workingDay
    );
}
