
package com.assignment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentManagementTest {

    @Test
    void testAddStudent() {
        StudentManagement management = new StudentManagement();

        management.addStudent("Arun");

        assertEquals(1, management.getStudentCount());
    }

    @Test
    void testSearchStudent() {
        StudentManagement management = new StudentManagement();

        management.addStudent("Kiran");

        assertTrue(management.searchStudent("Kiran"));
        assertFalse(management.searchStudent("Arun"));
    }

    @Test
    void testMultipleStudents() {
        StudentManagement management = new StudentManagement();

        management.addStudent("Arun");
        management.addStudent("Kiran");
        management.addStudent("Priya");

        assertEquals(3, management.getStudentCount());
    }
}
