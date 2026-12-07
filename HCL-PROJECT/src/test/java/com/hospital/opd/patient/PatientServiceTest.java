
package com.hospital.opd.patient;

import com.hospital.opd.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    private Patient patient;

    @BeforeEach
    void setUp() {
        patient = new Patient();
        patient.setId(1L);
        patient.setFullName("Test Patient");
    }

    // Test 1: Register patient and generate Medical ID
    @Test
    void registerPatient_shouldGenerateMedicalId() {

        when(patientRepository.save(any(Patient.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Patient result = patientService.registerPatient(patient);

        assertNotNull(result.getMedicalId());
        assertTrue(result.getMedicalId().startsWith("MED-"));
        assertEquals(16, result.getMedicalId().length());

        verify(patientRepository, times(1)).save(patient);
    }

    // Test 2: Get all patients
    @Test
    void getAllPatients_shouldReturnPatientList() {

        when(patientRepository.findAll())
                .thenReturn(List.of(patient));

        List<Patient> result = patientService.getAllPatients();

        assertEquals(1, result.size());
        assertEquals("Test Patient", result.get(0).getFullName());

        verify(patientRepository, times(1)).findAll();
    }

    // Test 3: Get patient by ID
    @Test
    void getPatientById_shouldReturnPatient() {

        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(patient));

        Patient result = patientService.getPatientById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Test Patient", result.getFullName());

        verify(patientRepository, times(1)).findById(1L);
    }

    // Test 4: Patient not found
    @Test
    void getPatientById_shouldThrowExceptionWhenNotFound() {

        when(patientRepository.findById(999L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception =
                assertThrows(
                        ResourceNotFoundException.class,
                        () -> patientService.getPatientById(999L)
                );

        assertEquals(
                "Patient not found with ID: 999",
                exception.getMessage()
        );
    }

    // Test 5: Delete patient
    @Test
    void deletePatient_shouldDeleteExistingPatient() {

        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(patient));

        patientService.deletePatient(1L);

        verify(patientRepository, times(1)).findById(1L);
        verify(patientRepository, times(1)).delete(patient);
    }
}
