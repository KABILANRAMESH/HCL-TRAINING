
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentPerformanceAnalytics {

    public static void main(String[] args) {

        // 1. Add 10 student records
        List<Student> students = List.of(
                new Student(101, "Arun", "CSE", 5, 85, 90, 80),
                new Student(102, "Bala", "ECE", 5, 70, 75, 80),
                new Student(103, "Charan", "IT", 5, 90, 95, 92),
                new Student(104, "Deepa", "CSE", 5, 88, 82, 91),
                new Student(105, "Ezhil", "ECE", 5, 65, 70, 68),
                new Student(106, "Farhan", "IT", 5, 78, 85, 80),
                new Student(107, "Gokul", "CSE", 5, 95, 98, 96),
                new Student(108, "Hari", "ECE", 5, 82, 86, 84),
                new Student(109, "Indhu", "IT", 5, 72, 75, 78),
                new Student(110, "Jeeva", "CSE", 5, 80, 85, 90)
        );

        // 2. Display all student details
        System.out.println("ALL STUDENT DETAILS");
        students.forEach(System.out::println);

        // 3. Filter students scoring above 75%
        System.out.println("\nSTUDENTS SCORING ABOVE 75%");

        Predicate<Student> highScore = s -> s.getPercentage() > 75;

        students.stream()
                .filter(highScore)
                .forEach(System.out::println);

        // 4. Calculate average marks
        double average = students.stream()
                .mapToDouble(Student::getAverage)
                .average()
                .orElse(0.0);

        System.out.println("\nOVERALL AVERAGE: " + average);

        // 5. Find student with highest total marks
        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotalMarks));

        System.out.println("\nTOPPER");
        topper.ifPresent(System.out::println);

        // 6. Group students by department
        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment));

        System.out.println("\nDEPARTMENT-WISE STUDENTS");

        departmentGroups.forEach((department, list) -> {
            System.out.println("\n" + department);
            list.forEach(System.out::println);
        });

        // 7. Sort students by total marks
        System.out.println("\nSTUDENTS SORTED BY TOTAL MARKS");

        students.stream()
                .sorted(Comparator.comparingDouble(
                        Student::getTotalMarks).reversed())
                .forEach(System.out::println);

        // 8. Optional - handle unavailable student
        System.out.println("\nSEARCH STUDENT");

        Optional<Student> result = students.stream()
                .filter(s -> s.getStudentId() == 999)
                .findFirst();

        System.out.println(
                result.map(Student::getStudentName)
                        .orElse("Student record not found"));

        // 9. Department-wise performance report
        System.out.println("\nDEPARTMENT PERFORMANCE REPORT");

        Map<String, Double> report = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getDepartment,
                        Collectors.averagingDouble(
                                Student::getAverage)));

        report.forEach((department, avg) ->
                System.out.println(department +
                        " Average: " + String.format("%.2f", avg)));

        // 10. Asynchronous report using CompletableFuture
        System.out.println("\nASYNC PERFORMANCE REPORT");

        CompletableFuture<Void> future =
                CompletableFuture.runAsync(() -> {

                    System.out.println("Generating report...");

                    report.forEach((department, avg) ->
                            System.out.println(department +
                                    " : " + String.format("%.2f", avg)));
                });

        future.join();

        System.out.println("\nREPORT GENERATED SUCCESSFULLY");
    }
}
