
import java.util.*;
import java.util.function.*;

public class StudentManagement {

    // Student record with input validation
    record Student(int id, String name, int marks) {
        Student {
            if (id <= 0) {
                throw new IllegalArgumentException("Invalid student ID");
            }
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Student name cannot be empty");
            }
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100");
            }
        }
    }

    public static void main(String[] args) {

        // 1. Store 10 students in a collection
        List<Student> students = new ArrayList<>(List.of(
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
        ));

        // 2. Predicate: Filter passed students
        Predicate<Student> passed = student -> student.marks() >= 50;

        // 3. Function: Convert student into display string
        Function<Student, String> display = student ->
                student.id() + " - " + student.name()
                        + " - " + student.marks()
                        + " - Grade " + getGrade(student.marks());

        // 4. Consumer: Print student details
        Consumer<String> printer = System.out::println;

        System.out.println("========== PASSED STUDENTS ==========");

        students.stream()
                .filter(passed)
                .map(display)
                .forEach(printer);

        // 5. Count passed students
        long passedCount = students.stream()
                .filter(passed)
                .count();

        // 6. Find highest mark
        int highestMark = students.stream()
                .mapToInt(Student::marks)
                .max()
                .orElse(0);

        // 7. Calculate average mark
        double averageMark = students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);

        // 8. Create report using text block
        String report = """
                ========== STUDENT REPORT ==========

                Total Students  : %d
                Passed Students : %d
                Failed Students : %d
                Highest Mark    : %d
                Average Mark    : %.2f
                """.formatted(
                students.size(),
                passedCount,
                students.size() - passedCount,
                highestMark,
                averageMark
        );

        System.out.println(report);

        // 9. Search student using Optional
        int searchId = 103;

        Optional<Student> result = students.stream()
                .filter(student -> student.id() == searchId)
                .findFirst();

        result.ifPresentOrElse(
                student -> System.out.println("Student Found: " + student.name()),
                () -> System.out.println("Student Not Found: " + searchId)
        );

        // Search for a student who does not exist
        int invalidId = 999;

        Optional<Student> missingStudent = students.stream()
                .filter(student -> student.id() == invalidId)
                .findFirst();

        missingStudent.ifPresentOrElse(
                student -> System.out.println("Student Found: " + student.name()),
                () -> System.out.println("Student Not Found: " + invalidId)
        );

        // 10. Boundary tests
        System.out.println("\n========== BOUNDARY TESTS ==========");
        System.out.println("Grade for 0: " + getGrade(0));
        System.out.println("Grade for 50: " + getGrade(50));
        System.out.println("Grade for 100: " + getGrade(100));

        // 11. Invalid input tests
        System.out.println("\n========== INVALID INPUT TESTS ==========");

        try {
            new Student(111, "Test", 105);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Marks: " + e.getMessage());
        }

        try {
            new Student(-1, "Test", 80);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid ID: " + e.getMessage());
        }

        try {
            new Student(112, "", 80);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Name: " + e.getMessage());
        }
    }

    // 12. Switch expression: Convert marks into grades
    static String getGrade(int marks) {

        return switch (marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }
}
