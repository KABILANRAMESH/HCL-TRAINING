
package com.hcl.student.service;

import com.hcl.student.dto.StudentDTO;
import com.hcl.student.dto.StudentPatchDTO;
import com.hcl.student.entity.Student;
import com.hcl.student.exception.StudentNotFoundException;
import com.hcl.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: " + id));
    }

    public Student addStudent(StudentDTO dto) {
        Student student = new Student(
                dto.getName(),
                dto.getEmail(),
                dto.getDepartment(),
                dto.getAge()
        );

        return repository.save(student);
    }

    public Student updateStudent(Long id, StudentDTO dto) {
        Student student = getStudentById(id);

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setDepartment(dto.getDepartment());
        student.setAge(dto.getAge());

        return repository.save(student);
    }

    public Student patchStudent(Long id, StudentPatchDTO dto) {
        Student student = getStudentById(id);

        if (dto.getName() != null) {
            student.setName(dto.getName());
        }

        if (dto.getEmail() != null) {
            student.setEmail(dto.getEmail());
        }

        if (dto.getDepartment() != null) {
            student.setDepartment(dto.getDepartment());
        }

        if (dto.getAge() != null) {
            student.setAge(dto.getAge());
        }

        return repository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        repository.delete(student);
    }
}
