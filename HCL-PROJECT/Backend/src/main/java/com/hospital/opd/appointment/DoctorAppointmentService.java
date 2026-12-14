
package com.hospital.opd.appointment;

import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.doctor.DoctorRepository;
import com.hospital.opd.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DoctorAppointmentService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public DoctorAppointmentService(
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository) {

        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Transactional(readOnly = true)
    public List<DoctorAppointmentDTO> getMyAppointments(
            String email, LocalDate date) {

        Doctor doctor = doctorRepository.findByAppUserEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No Doctor profile is linked to this account"));

        List<Appointment> appointments;

        if (date == null) {
            appointments =
                    appointmentRepository.findByDoctorId(doctor.getId());
        } else {
            appointments =
                    appointmentRepository.findByDoctorIdAndAppointmentDate(
                            doctor.getId(), date);
        }

        return appointments.stream()
                .map(this::convertToDTO)
                .toList();
    }

    private DoctorAppointmentDTO convertToDTO(
            Appointment appointment) {

        return new DoctorAppointmentDTO(
                appointment.getId(),
                appointment.getPatient().getId(),
                appointment.getPatient().getFullName(),
                appointment.getPatient().getPhoneNumber(),
                appointment.getDoctor().getId(),
                appointment.getDoctor().getFullName(),
                appointment.getDoctor().getDepartment()
                        .getDepartmentName(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                appointment.getStatus(),
                appointment.getTokenNumber()
        );
    }
}
