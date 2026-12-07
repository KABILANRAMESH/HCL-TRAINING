
package com.hospital.opd.doctor;

import com.hospital.opd.department.Department;
import com.hospital.opd.department.DepartmentRepository;
import com.hospital.opd.department.DepartmentService;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DoctorService doctorService;

    private Doctor doctor;
    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department(
                "Cardiology",
                "Heart department",
                "First Floor",
                "9876543210"
        );
        department.setId(1L);

        doctor = new Doctor(
                "Dr. Test",
                "doctor@test.com",
                "9876543211",
                "Cardiology",
                "MBBS",
                5,
                500.0,
                department
        );
        doctor.setId(1L);
    }

    @Test
    void createDoctor_shouldSaveDoctor() {

        when(doctorRepository.existsByEmail("doctor@test.com"))
                .thenReturn(false);

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(doctorRepository.save(doctor))
                .thenReturn(doctor);

        Doctor result = doctorService.createDoctor(doctor);

        assertNotNull(result);
        assertEquals("Dr. Test", result.getFullName());

        verify(doctorRepository).save(doctor);
    }

    @Test
    void createDoctor_shouldThrowConflictForDuplicateEmail() {

        when(doctorRepository.existsByEmail("doctor@test.com"))
                .thenReturn(true);

        assertThrows(
                ConflictException.class,
                () -> doctorService.createDoctor(doctor)
        );

        verify(doctorRepository, never()).save(any(Doctor.class));
    }

    @Test
    void getDoctorById_shouldReturnDoctor() {

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        Doctor result = doctorService.getDoctorById(1L);

        assertEquals("Dr. Test", result.getFullName());
        assertEquals(1L, result.getId());
    }

    @Test
    void getDoctorById_shouldThrowExceptionWhenNotFound() {

        when(doctorRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> doctorService.getDoctorById(999L)
        );
    }

    @Test
    void deleteDoctor_shouldDeleteExistingDoctor() {

        when(doctorRepository.findById(1L))
                .thenReturn(Optional.of(doctor));

        doctorService.deleteDoctor(1L);

        verify(doctorRepository).delete(doctor);
    }
}
