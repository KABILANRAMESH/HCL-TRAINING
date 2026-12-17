
package com.hcl.student.controller;

import com.hcl.student.dto.StudentDTO;
import com.hcl.student.dto.StudentPatchDTO;
import com.hcl.student.entity.Student;
import com.hcl.student.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(
            @Valid @RequestBody StudentDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.addStudent(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO dto) {

        return ResponseEntity.ok(service.updateStudent(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Student> patchStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentPatchDTO dto) {

        return ResponseEntity.ok(service.patchStudent(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {

        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
