
import java.util.Optional;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class OptionalDateTimeDemo {

    public static void main(String[] args) {

        // 1. Optional.of()
        Optional<String> patientName =
                Optional.of("Kabilan");

        System.out.println("Patient Name: " + patientName.get());

        // 2. Optional.ofNullable()
        String phone = null;

        Optional<String> patientPhone =
                Optional.ofNullable(phone);

        System.out.println("Phone: "
                + patientPhone.orElse("Not Available"));

        // 3. Optional.empty()
        Optional<String> address = Optional.empty();

        System.out.println("Address Present: "
                + address.isPresent());

        // 4. ifPresent()
        patientName.ifPresent(name ->
                System.out.println("Welcome " + name));

        // 5. orElse()
        System.out.println("Default Name: "
                + address.orElse("Unknown"));

        // 6. orElseGet()
        System.out.println("Default Address: "
                + address.orElseGet(() -> "Not Provided"));

        // 7. orElseThrow()
        Optional<String> doctorName =
                Optional.of("Dr. Arun");

        System.out.println("Doctor: "
                + doctorName.orElseThrow());

        // 8. LocalDate
        LocalDate today = LocalDate.now();

        System.out.println("\nToday's Date: " + today);

        // 9. LocalTime
        LocalTime currentTime = LocalTime.now();

        System.out.println("Current Time: " + currentTime);

        // 10. LocalDateTime
        LocalDateTime appointment =
                LocalDateTime.of(2026, 12, 5, 10, 30);

        System.out.println("Appointment: " + appointment);

        // 11. Add and subtract days
        System.out.println("After 5 Days: "
                + today.plusDays(5));

        System.out.println("Before 2 Days: "
                + today.minusDays(2));

        // 12. Period
        LocalDate appointmentDate =
                LocalDate.of(2026, 12, 5);

        Period period =
                Period.between(today, appointmentDate);

        System.out.println("Period: "
                + period.getDays() + " days");

        // 13. Duration
        LocalTime start =
                LocalTime.of(10, 0);

        LocalTime end =
                LocalTime.of(11, 30);

        Duration duration =
                Duration.between(start, end);

        System.out.println("Appointment Duration: "
                + duration.toMinutes() + " minutes");

        // 14. DateTimeFormatter
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        System.out.println("Formatted Appointment: "
                + appointment.format(formatter));
    }
}
