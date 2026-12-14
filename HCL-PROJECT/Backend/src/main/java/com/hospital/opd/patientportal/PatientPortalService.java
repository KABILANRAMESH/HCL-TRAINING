
package com.hospital.opd.patientportal;

import com.hospital.opd.appointment.Appointment;
import com.hospital.opd.appointment.AppointmentRepository;
import com.hospital.opd.appointment.AppointmentService;
import com.hospital.opd.appointment.AppointmentStatus;
import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.patient.Patient;
import com.hospital.opd.patient.PatientRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PatientPortalService {

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final AppointmentService appointmentService;

    public PatientPortalService(
            PatientRepository patientRepository,
            AppointmentRepository appointmentRepository,
            AppointmentService appointmentService
    ) {
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.appointmentService = appointmentService;
    }

    private Patient getPatient(String email) {
        return patientRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Patient profile not found. Please contact reception."
                ));
    }

    @Transactional(readOnly = true)
    public PatientProfileResponse getProfile(String email) {
        return PatientProfileResponse.from(getPatient(email));
    }

    @Transactional(readOnly = true)
    public List<PatientAppointmentResponse> getMyAppointments(String email) {
        Patient patient = getPatient(email);

        return appointmentRepository.findByPatientId(patient.getId())
                .stream()
                .map(PatientAppointmentResponse::from)
                .toList();
    }

    @Transactional
    public PatientAppointmentResponse bookAppointment(
            String email,
            PatientAppointmentRequest request
    ) {
        Patient patient = getPatient(email);

        if (request.doctorId() == null
                || request.appointmentDate() == null
                || request.appointmentTime() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Doctor, appointment date and time are required."
            );
        }

        Appointment appointment = new Appointment();

        appointment.setPatient(patient);

        Doctor doctor = new Doctor();
        doctor.setId(request.doctorId());

        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.appointmentDate());
        appointment.setAppointmentTime(request.appointmentTime());

        Appointment savedAppointment =
                appointmentService.bookAppointment(appointment);

        return PatientAppointmentResponse.from(savedAppointment);
    }

    @Transactional
    public PatientAppointmentResponse cancelAppointment(
            String email,
            Long appointmentId
    ) {
        Patient patient = getPatient(email);

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Appointment not found."
                ));

        if (!appointment.getPatient().getId().equals(patient.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot cancel another patient's appointment."
            );
        }

        if (appointment.getStatus() == AppointmentStatus.CANCELLED
                || appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This appointment cannot be cancelled."
            );
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        Appointment savedAppointment =
                appointmentRepository.save(appointment);

        return PatientAppointmentResponse.from(savedAppointment);
    }
}
