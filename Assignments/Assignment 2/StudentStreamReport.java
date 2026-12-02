
import java.util.*;

public class StudentStreamReport {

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

        // 1. Count passed students
        long passedCount = students.stream()
                .filter(student -> student.marks() >= 50)
                .count();

        // 2. Find highest mark
        int highestMark = students.stream()
                .mapToInt(Student::marks)
                .max()
                .orElse(0);

        // 3. Calculate average mark
        double averageMark = students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);

        // 4. Search student using Optional
        int searchId = 103;

        Optional<Student> result = students.stream()
                .filter(student -> student.id() == searchId)
                .findFirst();

        result.ifPresentOrElse(
                student -> System.out.println("Student Found: " + student.name()),
                () -> System.out.println("Student Not Found: " + searchId)
        );

        // Search for a missing student
        int invalidId = 999;

        Optional<Student> missingStudent = students.stream()
                .filter(student -> student.id() == invalidId)
                .findFirst();

        missingStudent.ifPresentOrElse(
                student -> System.out.println("Student Found: " + student.name()),
                () -> System.out.println("Student Not Found: " + invalidId)
        );

        // 5. Create report using text block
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

        // 6. Boundary tests
        System.out.println("========== BOUNDARY TESTS ==========");
        System.out.println("Grade for 0: " + getGrade(0));
        System.out.println("Grade for 50: " + getGrade(50));
        System.out.println("Grade for 100: " + getGrade(100));
    }

    // 7. Switch expression for grades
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
