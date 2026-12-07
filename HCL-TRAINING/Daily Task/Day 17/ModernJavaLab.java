
import java.util.List;
import java.util.Set;
import java.util.Map;

public class ModernJavaLab {

    // 1. Record with compact constructor and validation
    record Student(int id, String name) {
        Student {
            name = name.strip();

            if (id <= 0) {
                throw new IllegalArgumentException("ID must be positive");
            }

            if (name.isBlank()) {
                throw new IllegalArgumentException("Name cannot be blank");
            }
        }
    }

    // 2. Sealed interface
    sealed interface Shape permits Circle, Rectangle, Triangle {
    }

    record Circle(double radius) implements Shape {
    }

    record Rectangle(double length, double width) implements Shape {
    }

    record Triangle(double base, double height) implements Shape {
    }

    // 3. Switch expression with pattern matching
    static double calculateArea(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.length() * r.width();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) {

        System.out.println("===== JAVA 9–21 MODERN FEATURES =====");

        // 4. Records
        Student student = new Student(101, "  Arun  ");
        System.out.println("\nStudent: " + student);
        System.out.println("Student name: " + student.name());

        // 5. Pattern matching with instanceof
        Object value = "Modern Java";

        if (value instanceof String message) {
            System.out.println("\nPattern matching: " + message);
        }

        // 6. Sealed shapes and switch expressions
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(10, 4),
                new Triangle(6, 8)
        };

        System.out.println("\n===== SHAPE AREAS =====");

        for (Shape shape : shapes) {
            System.out.println(
                    shape.getClass().getSimpleName()
                            + " Area: "
                            + String.format("%.2f", calculateArea(shape))
            );
        }

        // 7. Text block
        String invoiceEmail = """
                Dear Customer,

                Your invoice has been generated successfully.
                Invoice Number: INV-101
                Amount: Rs. 2500

                Thank you!
                """;

        System.out.println("\n===== INVOICE EMAIL =====");
        System.out.println(invoiceEmail);

        // 8. var keyword
        var city = "Chennai";
        var amount = 2500;

        System.out.println("City: " + city);
        System.out.println("Amount: " + amount);

        // 9. Immutable collections
        List<String> courses = List.of("Java", "Spring Boot", "SQL");
        Set<Integer> numbers = Set.of(10, 20, 30);
        Map<Integer, String> students = Map.of(
                101, "Arun",
                102, "Kiran"
        );

        System.out.println("\n===== IMMUTABLE COLLECTIONS =====");
        System.out.println("Courses: " + courses);
        System.out.println("Numbers: " + numbers);
        System.out.println("Students: " + students);

        try {
            courses.add("React");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify List.of(): " + e);
        }

        // 10. Modern String methods
        String input = "   Hello Java 21   ";

        System.out.println("\n===== STRING METHODS =====");
        System.out.println("Is blank: " + "   ".isBlank());
        System.out.println("Stripped text: " + input.strip());
        System.out.println("Repeated text: " + "Java ".repeat(3));

        String data = """
                Java
                Spring Boot
                MySQL
                """;

        System.out.println("Lines:");
        data.lines().forEach(System.out::println);

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}
