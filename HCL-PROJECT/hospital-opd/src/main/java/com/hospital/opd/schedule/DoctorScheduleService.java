
package com.hospital.opd.schedule;

import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.doctor.DoctorRepository;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorScheduleService {

    private final DoctorScheduleRepository scheduleRepository;
    private final DoctorRepository doctorRepository;

    public DoctorScheduleService(
            DoctorScheduleRepository scheduleRepository,
            DoctorRepository doctorRepository) {

        this.scheduleRepository = scheduleRepository;
        this.doctorRepository = doctorRepository;
    }

    // Create a new doctor schedule
    public DoctorSchedule createSchedule(DoctorSchedule schedule) {

        if (schedule.getDoctor() == null ||
                schedule.getDoctor().getId() == null) {
            throw new ConflictException("Doctor ID is required");
        }

        Long doctorId = schedule.getDoctor().getId();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found with ID: " + doctorId));

        if (schedule.getStartTime() == null ||
                schedule.getEndTime() == null) {
            throw new ConflictException(
                    "Schedule start time and end time are required");
        }

        if (!schedule.getStartTime().isBefore(schedule.getEndTime())) {
            throw new ConflictException(
                    "Start time must be before end time!");
        }

        if (schedule.getSlotDurationMinutes() <= 0) {
            throw new ConflictException(
                    "Slot duration must be greater than zero!");
        }

        schedule.setDoctor(doctor);

        return scheduleRepository.save(schedule);
    }

    // Get all schedules
    public List<DoctorSchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    // Get schedules by doctor ID
    public List<DoctorSchedule> getSchedulesByDoctorId(Long doctorId) {

        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException(
                    "Doctor not found with ID: " + doctorId);
        }

        return scheduleRepository.findByDoctorId(doctorId);
    }

    // Delete a schedule
    public void deleteSchedule(Long id) {

        DoctorSchedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Schedule not found with ID: " + id));

        scheduleRepository.delete(schedule);
    }
}
