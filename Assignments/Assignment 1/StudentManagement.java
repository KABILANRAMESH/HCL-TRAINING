import java.util.*;
import java.util.function.*;

public class StudentManagement {

    record Student(int id, String name, int marks) {}

    public static void main(String[] args) {

        // Store 10 students
        List<Student> students = List.of(
                new Student(101, "Arun", 85),
                new Student(102, "Bala", 45),
                new Student(103, "Kiran", 72),
                new Student(104, "Deepak", 95),
                new Student(105, "Ravi", 38),
                new Student(106, "Sanjay", 65),
                new Student(107, "Vijay", 55),
                new Student(108, "Manoj", 90),
                new Student(109, "Ajay", 42),
                new Student(110, "Kumar", 78)
        );

        // Predicate: Check whether student passed
        Predicate<Student> passed = student -> student.marks() >= 50;

        // Function: Convert student details into a string
        Function<Student, String> display = student ->
                student.id() + " - " + student.name()
                        + " - " + student.marks();

        // Consumer: Print student details
        Consumer<String> printer = System.out::println;

        System.out.println("========== PASSED STUDENTS ==========");

        students.stream()
                .filter(passed)
                .map(display)
                .forEach(printer);
    }
}