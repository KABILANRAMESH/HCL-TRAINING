
-- Day 19: CRUD Operations
-- Hospital OPD Management System

USE hospital_opd_day19;

-- =========================================
-- PART 1: BASIC CRUD OPERATIONS
-- =========================================

-- 1. SELECT: Display all doctors
SELECT * FROM doctors;

-- 2. INSERT: Add a new department
INSERT INTO departments (department_name, description)
VALUES ('ENT', 'Ear, Nose and Throat treatment');

-- 3. UPDATE: Update a doctor's consultation fee
UPDATE doctors
SET consultation_fee = 800.00
WHERE doctor_id = 2;

-- 4. DELETE: Delete the department inserted above
DELETE FROM departments
WHERE department_name = 'ENT';


-- =========================================
-- PART 2: 12 FILTERING AND SORTING QUESTIONS
-- =========================================

-- Q1. Display all doctors whose consultation fee
-- is between 450 and 650.
SELECT *
FROM doctors
WHERE consultation_fee BETWEEN 450 AND 650;


-- Q2. Display patients whose names start with 'A'.
SELECT *
FROM patients
WHERE patient_name LIKE 'A%';


-- Q3. Display doctors belonging to departments
-- 1, 2 and 3.
SELECT *
FROM doctors
WHERE department_id IN (1, 2, 3);


-- Q4. Display doctors whose consultation fee
-- is greater than 500.
SELECT *
FROM doctors
WHERE consultation_fee > 500;


-- Q5. Display patients whose names contain 'Kumar'.
SELECT *
FROM patients
WHERE patient_name LIKE '%Kumar%';


-- Q6. Display patients whose address is Salem
-- or Namakkal.
SELECT *
FROM patients
WHERE address IN ('Salem', 'Namakkal');


-- Q7. Display appointments that are still BOOKED.
SELECT *
FROM appointments
WHERE status = 'BOOKED';


-- Q8. Display bills whose payment date is NULL.
SELECT *
FROM bills
WHERE payment_date IS NULL;


-- Q9. Display doctors in ascending order
-- of consultation fee.
SELECT *
FROM doctors
ORDER BY consultation_fee ASC;


-- Q10. Display the five doctors with the
-- highest consultation fees.
SELECT *
FROM doctors
ORDER BY consultation_fee DESC
LIMIT 5;


-- Q11. Display patients born between
-- 1999 and 2001.
SELECT *
FROM patients
WHERE date_of_birth BETWEEN '1999-01-01' AND '2001-12-31';


-- Q12. Display doctor names, department names
-- and consultation fees.
SELECT
    d.doctor_name,
    dep.department_name,
    d.consultation_fee
FROM doctors d
JOIN departments dep
ON d.department_id = dep.department_id
ORDER BY dep.department_name;


-- =========================================
-- PART 3: SAFE UPDATE USING TRANSACTION
-- =========================================

-- Start a transaction
START TRANSACTION;

-- Check the original consultation fee
SELECT doctor_id, doctor_name, consultation_fee
FROM doctors
WHERE doctor_id = 1;

-- Update only the selected doctor
UPDATE doctors
SET consultation_fee = 900.00
WHERE doctor_id = 1;

-- Check the updated value
SELECT doctor_id, doctor_name, consultation_fee
FROM doctors
WHERE doctor_id = 1;

-- Undo the change for practice
ROLLBACK;

-- Confirm that the original value is restored
SELECT doctor_id, doctor_name, consultation_fee
FROM doctors
WHERE doctor_id = 1;


-- =========================================
-- PART 4: SAFE DELETE USING TRANSACTION
-- =========================================

START TRANSACTION;

-- Insert a temporary department
INSERT INTO departments (department_name, description)
VALUES ('Temporary Delete Test', 'Transaction practice');

-- Store the newly created department ID
SET @temp_department_id = LAST_INSERT_ID();

-- Check the inserted record
SELECT *
FROM departments
WHERE department_id = @temp_department_id;

-- Delete the temporary department
DELETE FROM departments
WHERE department_id = @temp_department_id;

-- Undo the deletion and insertion
ROLLBACK;

-- Confirm the original data is unchanged
SELECT *
FROM departments
WHERE department_id = @temp_department_id;


-- =========================================
-- PART 5: DDL AND DML EXAMPLES
-- =========================================

-- DDL: Create a temporary practice table
CREATE TABLE IF NOT EXISTS practice_table (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    amount DECIMAL(10,2),
    joining_date DATE
);

-- DML: Insert a record
INSERT INTO practice_table (name, amount, joining_date)
VALUES ('Arun', 25000.00, '2026-12-07');

-- DML: Display records
SELECT * FROM practice_table;

-- DML: Update a record
UPDATE practice_table
SET amount = 30000.00
WHERE id = 1;

-- DML: Delete a record
DELETE FROM practice_table
WHERE id = 1;

-- DDL: Remove the practice table
DROP TABLE practice_table;


-- =========================================
-- PART 6: FINAL VERIFICATION
-- =========================================

SELECT COUNT(*) AS total_patients FROM patients;

SELECT COUNT(*) AS total_doctors FROM doctors;

SELECT COUNT(*) AS total_appointments FROM appointments;

SELECT COUNT(*) AS total_bills FROM bills;
