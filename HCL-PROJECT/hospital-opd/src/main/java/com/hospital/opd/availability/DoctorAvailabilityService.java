
package com.hospital.opd.availability;

import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.doctor.DoctorRepository;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class DoctorAvailabilityService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public DoctorAvailabilityService(
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository) {

        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public CompletableFuture<List<DoctorAvailabilityDTO>>
    checkAvailability(LocalDate date, LocalTime time) {

        List<Doctor> doctors = doctorRepository.findAll();

        List<CompletableFuture<DoctorAvailabilityDTO>> futures =
                doctors.stream()
                        .map(doctor -> CompletableFuture.supplyAsync(() -> {

                            boolean booked =
                                    appointmentRepository
                                            .existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                                                    doctor.getId(),
                                                    date,
                                                    time,
                                                    AppointmentStatus.CANCELLED
                                            );

                            return new DoctorAvailabilityDTO(
                                    doctor.getId(),
                                    doctor.getFullName(),
                                    !booked,
                                    booked ? "Not Available" : "Available"
                            );
                        }))
                        .toList();

        return CompletableFuture
                .allOf(futures.toArray(new CompletableFuture[0]))
                .thenApply(v -> futures.stream()
                        .map(CompletableFuture::join)
                        .toList());
    }
}
