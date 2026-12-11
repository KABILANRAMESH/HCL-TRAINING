import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class AIStreamPractice {
    record Appointment(int appointmentId, String patientName, String doctorName, String status) {}

    public static void main(String[] args) {
        List<Appointment> appointments = List.of(
                new Appointment(101, "Alice Brown", "Dr. Patel", "COMPLETED"),
                new Appointment(102, "Brian Smith", "Dr. Chen", "SCHEDULED"),
                new Appointment(103, "Carla Jones", "Dr. Patel", "COMPLETED"),
                new Appointment(104, "David Wilson", "Dr. Kumar", "CANCELLED"),
                new Appointment(105, "Eva Davis", "Dr. Chen", "SCHEDULED")
        );

        System.out.println("Completed appointments:");
        // filter() keeps only appointments whose status is COMPLETED.
        appointments.stream()
                .filter(appointment -> appointment.status().equals("COMPLETED"))
                .forEach(appointment -> System.out.println(appointment));

        System.out.println("\nPatient names in uppercase:");
        // map() transforms each appointment into its patient's uppercase name.
        appointments.stream()
                .map(appointment -> appointment.patientName().toUpperCase())
                .forEach(name -> System.out.println(name));

        // groupingBy() groups appointments by status, and counting() counts each group.
        Map<String, Long> appointmentCountByStatus = appointments.stream()
                .collect(Collectors.groupingBy(
                        Appointment::status,
                        TreeMap::new,
                        Collectors.counting()
                ));

        System.out.println("\nAppointment count by status:");
        appointmentCountByStatus.forEach(
                (status, count) -> System.out.println(status + ": " + count)
        );
    }
}