
package com.hospital.opd.report;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.opd.OpdQueueRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final AppointmentRepository appointmentRepository;
    private final OpdQueueRepository opdQueueRepository;

    private static final Set<AppointmentStatus> ACTIVE_STATUSES =
            Set.of(
                    AppointmentStatus.BOOKED,
                    AppointmentStatus.CONFIRMED,
                    AppointmentStatus.CHECKED_IN,
                    AppointmentStatus.IN_CONSULTATION,
                    AppointmentStatus.COMPLETED
            );

    public ReportService(
            AppointmentRepository appointmentRepository,
            OpdQueueRepository opdQueueRepository) {

        this.appointmentRepository = appointmentRepository;
        this.opdQueueRepository = opdQueueRepository;
    }

    // Daily OPD patient footfall
    public Map<String, Object> getDailyFootfall(LocalDate date) {

        long totalPatients =
                opdQueueRepository.countByQueueDate(date);

        return Map.of(
                "date", date.toString(),
                "totalPatients", totalPatients
        );
    }

    // Department-wise appointment count
    public Map<String, Long> getDepartmentLoad(LocalDate date) {

        List<Appointment> appointments =
                appointmentRepository.findByAppointmentDate(date);

        return appointments.stream()
                .filter(appointment ->
                        ACTIVE_STATUSES.contains(appointment.getStatus()))
                .collect(Collectors.groupingBy(
                        appointment -> appointment.getDoctor()
                                .getDepartment().getDepartmentName(),
                        Collectors.counting()
                ));
    }

    // Doctor-wise appointment count
    public Map<String, Long> getDoctorLoad(LocalDate date) {

        List<Appointment> appointments =
                appointmentRepository.findByAppointmentDate(date);

        return appointments.stream()
                .filter(appointment ->
                        ACTIVE_STATUSES.contains(appointment.getStatus()))
                .collect(Collectors.groupingBy(
                        appointment -> appointment.getDoctor()
                                .getFullName(),
                        Collectors.counting()
                ));
    }
}
