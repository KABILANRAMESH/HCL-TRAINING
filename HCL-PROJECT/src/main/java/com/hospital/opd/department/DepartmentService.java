
package com.hospital.opd.department;

import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Create department
    public Department createDepartment(Department department) {

        if (departmentRepository.existsByDepartmentName(
                department.getDepartmentName())) {
            throw new ConflictException("Department already exists!");
        }

        return departmentRepository.save(department);
    }

    // Get all departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get department by ID
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with ID: " + id));
    }

    // Update department
    public Department updateDepartment(Long id, Department department) {

        Department existingDepartment = getDepartmentById(id);

        existingDepartment.setDepartmentName(department.getDepartmentName());
        existingDepartment.setDescription(department.getDescription());
        existingDepartment.setLocation(department.getLocation());
        existingDepartment.setContactNumber(department.getContactNumber());

        return departmentRepository.save(existingDepartment);
    }

    // Delete department
    public void deleteDepartment(Long id) {

        Department department = getDepartmentById(id);

        departmentRepository.delete(department);
    }
}
