package com.example.assignment8;

import com.example.assignment8.model.Student;
import com.example.assignment8.repository.StudentRepository;
import com.example.assignment8.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @ParameterizedTest
    @CsvSource({
        "0, Fail", "49, Fail", "50, Pass", "74, Pass",
        "75, Distinction", "100, Distinction"
    })
    void testGradeBoundaries(int marks, String expected) {
        assertEquals(expected, service.calculateGrade(marks));
    }

    @Test
    void testNegativeMarks() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateGrade(-1));
    }

    @Test
    void testMarksAbove100() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateGrade(101));
    }

    @Test
    void testSaveStudent() {
        Student student = new Student("Arun", 85);
        when(repository.save(student)).thenReturn(student);
        Student result = service.saveStudent(student);
        assertEquals("Arun", result.getName());
        assertEquals(85, result.getMarks());
        verify(repository, times(1)).save(student);
    }

    @Test
    void testInvalidStudentNotSaved() {
        Student student = new Student("Arun", 110);
        assertThrows(IllegalArgumentException.class, () -> service.saveStudent(student));
        verify(repository, never()).save(student);
    }
}
