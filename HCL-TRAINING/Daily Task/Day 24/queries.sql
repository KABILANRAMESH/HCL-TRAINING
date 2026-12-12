
USE hospital_opd;

-- =========================================
-- DAY 24: ASSESSMENT 2 - SQL CHECKPOINT
-- =========================================

-- Q1. Display patient names with their doctor names.
-- Concept: INNER JOIN

SELECT
    p.patient_name,
    d.doctor_name,
    a.appointment_date
FROM appointments a
         INNER JOIN patients p
                    ON a.patient_id = p.patient_id
         INNER JOIN doctors d
                    ON a.doctor_id = d.doctor_id;


-- Q2. Display all doctors and their appointment details.
-- Include doctors even if they have no appointments.
-- Concept: LEFT JOIN

SELECT
    d.doctor_name,
    a.appointment_id,
    a.appointment_status
FROM doctors d
         LEFT JOIN appointments a
                   ON d.doctor_id = a.doctor_id;


-- Q3. Display all patients and their appointment details.
-- Concept: RIGHT JOIN

SELECT
    p.patient_name,
    a.appointment_id,
    a.appointment_date
FROM appointments a
         RIGHT JOIN patients p
                    ON a.patient_id = p.patient_id;


-- Q4. Find the total number of appointments
-- handled by each doctor.
-- Concept: COUNT, GROUP BY

SELECT
    d.doctor_name,
    COUNT(a.appointment_id) AS total_appointments
FROM doctors d
         LEFT JOIN appointments a
                   ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_id, d.doctor_name;


-- Q5. Find the total revenue collected from paid bills.
-- Concept: SUM, WHERE

SELECT
    SUM(amount) AS total_revenue
FROM bills
WHERE payment_status = 'PAID';


-- Q6. Find the average consultation fee of doctors.
-- Concept: AVG

SELECT
    AVG(consultation_fee) AS average_fee
FROM doctors;


-- Q7. Display doctors who have more than one appointment.
-- Concept: GROUP BY, HAVING

SELECT
    d.doctor_name,
    COUNT(a.appointment_id) AS total_appointments
FROM doctors d
         JOIN appointments a
              ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_id, d.doctor_name
HAVING COUNT(a.appointment_id) > 1;


-- Q8. Find patients who have booked appointments.
-- Concept: Subquery

SELECT patient_name
FROM patients
WHERE patient_id IN (
    SELECT patient_id
    FROM appointments
);


-- Q9. Display patients who have pending bills.
-- Concept: Multiple JOINs and WHERE

SELECT
    p.patient_name,
    d.doctor_name,
    b.amount,
    b.payment_status
FROM bills b
         JOIN appointments a
              ON b.appointment_id = a.appointment_id
         JOIN patients p
              ON a.patient_id = p.patient_id
         JOIN doctors d
              ON a.doctor_id = d.doctor_id
WHERE b.payment_status = 'PENDING';


-- Q10. Display the number of appointments
-- under each appointment status.
-- Concept: COUNT, GROUP BY

SELECT
    appointment_status,
    COUNT(*) AS total
FROM appointments
GROUP BY appointment_status;


-- =========================================
-- CONSTRAINT TESTING
-- =========================================

-- These statements should fail.
-- Uncomment and execute individually to test.

-- INSERT INTO patients
-- (patient_name, age, gender, phone)
-- VALUES ('Test Patient', -5, 'Male', '9999999999');
-- CHECK constraint violation.

-- INSERT INTO patients
-- (patient_name, age, gender, phone)
-- VALUES ('Test Patient', 25, 'Male', '9876543210');
-- UNIQUE constraint violation.


-- =========================================
-- TRANSACTION TESTING
-- =========================================

-- Example 1: COMMIT with SAVEPOINT

START TRANSACTION;

UPDATE bills
SET amount = amount + 0
WHERE bill_id = 1;

SAVEPOINT sp1;

UPDATE bills
SET amount = amount + 0
WHERE bill_id = 2;

ROLLBACK TO SAVEPOINT sp1;

COMMIT;


-- Example 2: ROLLBACK

START TRANSACTION;

UPDATE bills
SET amount = amount + 100
WHERE bill_id = 1;

ROLLBACK;

-- Verify that the original amount remains unchanged.

SELECT * FROM bills;


-- =========================================
-- NORMALISATION NOTES
-- =========================================

-- 1NF: Each column contains atomic values.
-- 2NF: No partial dependency on a composite key.
-- 3NF: No transitive dependency.
-- Separate tables are created for patients,
-- doctors, departments and appointments.
