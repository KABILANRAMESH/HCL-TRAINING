# AI Usage – Day 23

## Java Streams

1. AI suggested TreeMap::new in groupingBy. It was unnecessary because alphabetical sorting was not required.
2. AI used a lambda for printing. I simplified it using System.out::println.

## SQL Queries

1. AI used incorrect column names such as id and full_name. I corrected them to patient_id, patient_name, doctor_id and doctor_name.
2. AI assumed appointments had a doctor_id column. I corrected the JOIN using schedule_slots because appointments are linked to doctors through slot_id.

## Testing

- Java Streams program executed successfully.
- SQL Query 1 executed successfully (0 completed appointments found).
- SQL Query 2 returned 20 doctors, each with 1 appointment.
- SQL Query 3 returned 0 rows because no doctor had more than 5 appointments.