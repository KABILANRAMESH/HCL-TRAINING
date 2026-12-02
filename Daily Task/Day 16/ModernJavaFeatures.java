
public class ModernJavaFeatures {

    // 1. Record (Java 16)
    record Patient(int id, String name) {}

    // 2. Sealed class (Java 17)
    sealed class Person permits Doctor, Receptionist {}

    final class Doctor extends Person {}

    final class Receptionist extends Person {}

    public static void main(String[] args) {

        // 3. var keyword (Java 10)
        var patientName = "Kabilan";
        var patientAge = 22;

        System.out.println("Name: " + patientName);
        System.out.println("Age: " + patientAge);

        // 4. Text blocks (Java 15)
        String details = """
                Hospital OPD Management
                Department: Cardiology
                Status: Active
                """;

        System.out.println(details);

        // 5. Switch expression (Java 14)
        int choice = 2;

        String department = switch (choice) {
            case 1 -> "Cardiology";
            case 2 -> "Neurology";
            case 3 -> "Orthopedics";
            default -> "Invalid Department";
        };

        System.out.println("Department: " + department);

        // 6. Record
        Patient patient = new Patient(101, "Arun");

        System.out.println("Patient ID: " + patient.id());
        System.out.println("Patient Name: " + patient.name());

        // 7. Pattern matching for instanceof (Java 16)
        Object value = "Hospital";

        if (value instanceof String text) {
            System.out.println("String Length: " + text.length());
        }

        // 8. Pattern matching for switch (Java 21)
        Object data = 100;

        String result = switch (data) {
            case Integer number -> "Integer: " + number;
            case String text -> "String: " + text;
            case Double number -> "Double: " + number;
            default -> "Unknown Type";
        };

        System.out.println(result);
    }
}
