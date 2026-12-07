
package com.hospital.opd.department;

import com.hospital.opd.exception.ConflictException;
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
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department(
                "Cardiology",
                "Heart specialist department",
                "First Floor",
                "9876543210"
        );

        department.setId(1L);
    }

    // Test 1: Create department successfully
    @Test
    void createDepartment_shouldSaveDepartment() {

        when(departmentRepository.existsByDepartmentName("Cardiology"))
                .thenReturn(false);

        when(departmentRepository.save(department))
                .thenReturn(department);

        Department result =
                departmentService.createDepartment(department);

        assertNotNull(result);
        assertEquals("Cardiology", result.getDepartmentName());

        verify(departmentRepository, times(1))
                .existsByDepartmentName("Cardiology");

        verify(departmentRepository, times(1))
                .save(department);
    }

    // Test 2: Prevent duplicate department
    @Test
    void createDepartment_shouldThrowConflictWhenDuplicate() {

        when(departmentRepository.existsByDepartmentName("Cardiology"))
                .thenReturn(true);

        ConflictException exception = assertThrows(
                ConflictException.class,
                () -> departmentService.createDepartment(department)
        );

        assertEquals(
                "Department already exists!",
                exception.getMessage()
        );

        verify(departmentRepository, never()).save(any(Department.class));
    }

    // Test 3: Get all departments
    @Test
    void getAllDepartments_shouldReturnDepartmentList() {

        when(departmentRepository.findAll())
                .thenReturn(List.of(department));

        List<Department> result =
                departmentService.getAllDepartments();

        assertEquals(1, result.size());
        assertEquals("Cardiology",
                result.get(0).getDepartmentName());

        verify(departmentRepository, times(1)).findAll();
    }

    // Test 4: Get department by ID
    @Test
    void getDepartmentById_shouldReturnDepartment() {

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        Department result =
                departmentService.getDepartmentById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Cardiology", result.getDepartmentName());

        verify(departmentRepository, times(1))
                .findById(1L);
    }

    // Test 5: Department not found
    @Test
    void getDepartmentById_shouldThrowExceptionWhenNotFound() {

        when(departmentRepository.findById(999L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> departmentService.getDepartmentById(999L)
        );

        assertEquals(
                "Department not found with ID: 999",
                exception.getMessage()
        );
    }

    // Test 6: Update department
    @Test
    void updateDepartment_shouldUpdateDepartmentDetails() {

        Department updatedDepartment = new Department(
                "Neurology",
                "Brain and nervous system department",
                "Second Floor",
                "9876501234"
        );

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        when(departmentRepository.save(any(Department.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Department result =
                departmentService.updateDepartment(1L, updatedDepartment);

        assertEquals("Neurology", result.getDepartmentName());
        assertEquals(
                "Brain and nervous system department",
                result.getDescription()
        );
        assertEquals("Second Floor", result.getLocation());
        assertEquals("9876501234", result.getContactNumber());

        verify(departmentRepository, times(1))
                .save(department);
    }

    // Test 7: Delete department
    @Test
    void deleteDepartment_shouldDeleteExistingDepartment() {

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        departmentService.deleteDepartment(1L);

        verify(departmentRepository, times(1))
                .findById(1L);

        verify(departmentRepository, times(1))
                .delete(department);
    }
}
