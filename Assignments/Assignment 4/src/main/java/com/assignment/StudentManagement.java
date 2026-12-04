
package com.assignment;

import java.util.ArrayList;
import java.util.List;

public class StudentManagement {

    private List<String> students = new ArrayList<>();

    public void addStudent(String name) {
        students.add(name);
    }

    public void displayStudents() {
        System.out.println("Student List:");

        for (String student : students) {
            System.out.println(student);
        }
    }

    public int getStudentCount() {
        return students.size();
    }

    public boolean searchStudent(String name) {
        return students.contains(name);
    }

    public static void main(String[] args) {

        StudentManagement management = new StudentManagement();

        management.addStudent("Arun");
        management.addStudent("Kiran");
        management.addStudent("Priya");

        management.displayStudents();

        System.out.println("Total Students: " + management.getStudentCount());
        System.out.println("Is Kiran present? " + management.searchStudent("Kiran"));
    }
}
