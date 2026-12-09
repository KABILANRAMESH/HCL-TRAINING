
USE hospital_opd_day19;

-- =====================================================
-- DAY 21: VIEWS, INDEXING AND CONSTRAINTS
-- HOSPITAL OPD MANAGEMENT SYSTEM
-- =====================================================


-- =====================================================
-- PART 1: DISPLAY EXISTING TABLES
-- =====================================================

SHOW TABLES;


-- =====================================================
-- PART 2: DISPLAY EXISTING COLUMNS AND CONSTRAINTS
-- =====================================================

SELECT
    TABLE_NAME,
    COLUMN_NAME,
    COLUMN_TYPE,
    IS_NULLABLE,
    COLUMN_KEY,
    COLUMN_DEFAULT
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = 'hospital_opd_day19'
ORDER BY TABLE_NAME, ORDINAL_POSITION;


-- Display existing constraints

SELECT
    TABLE_NAME,
    CONSTRAINT_NAME,
    CONSTRAINT_TYPE
FROM INFORMATION_SCHEMA.TABLE_CONSTRAINTS
WHERE CONSTRAINT_SCHEMA = 'hospital_opd_day19'
ORDER BY TABLE_NAME, CONSTRAINT_TYPE;


-- =====================================================
-- PART 3: DISPLAY EXISTING FOREIGN KEYS
-- =====================================================

SELECT
    TABLE_NAME,
    COLUMN_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = 'hospital_opd_day19'
  AND REFERENCED_TABLE_NAME IS NOT NULL;


-- =====================================================
-- PART 4: DISPLAY EXISTING INDEXES
-- =====================================================

SHOW INDEX FROM appointments;

SHOW INDEX FROM doctors;

SHOW INDEX FROM bills;


-- =====================================================
-- PART 5: CHECK EXISTING BUSINESS DATA
-- =====================================================

SELECT DISTINCT status
FROM appointments;

SELECT DISTINCT payment_status
FROM bills;

SELECT MIN(consultation_fee) AS minimum_fee,
       MAX(consultation_fee) AS maximum_fee
FROM doctors;

SELECT MIN(amount) AS minimum_bill,
       MAX(amount) AS maximum_bill
FROM bills;


-- =====================================================
-- PART 6: INDEX PERFORMANCE - BEFORE INDEXING
-- =====================================================

EXPLAIN
SELECT *
FROM appointments
WHERE patient_id = 1
  AND status = 'BOOKED';


-- =====================================================
-- PART 7: CREATE COMPOSITE INDEX
-- =====================================================

CREATE INDEX idx_appointments_patient_status
    ON appointments(patient_id, status);


-- Create second justified index

CREATE INDEX idx_doctors_department_fee
    ON doctors(department_id, consultation_fee);


-- =====================================================
-- PART 8: INDEX PERFORMANCE - AFTER INDEXING
-- =====================================================

EXPLAIN
SELECT *
FROM appointments
WHERE patient_id = 1
  AND status = 'BOOKED';


EXPLAIN
SELECT *
FROM doctors
WHERE department_id = 1
  AND consultation_fee > 500;


-- =====================================================
-- PART 9: CREATE REPORTING VIEW
-- =====================================================

CREATE OR REPLACE VIEW doctor_appointment_report AS
SELECT
    d.doctor_id,
    d.doctor_name,
    dep.department_name,
    COUNT(a.appointment_id) AS total_appointments
FROM doctors d
         JOIN departments dep
              ON d.department_id = dep.department_id
         LEFT JOIN schedule_slots s
                   ON d.doctor_id = s.doctor_id
         LEFT JOIN appointments a
                   ON s.slot_id = a.slot_id
GROUP BY
    d.doctor_id,
    d.doctor_name,
    dep.department_name;


-- Display reporting view

SELECT *
FROM doctor_appointment_report;


-- =====================================================
-- PART 10: TEST FOREIGN KEY RESTRICTIONS
-- =====================================================

-- Display appointments before testing

SELECT *
FROM appointments;


-- Display patients before testing

SELECT *
FROM patients;


-- Inspect foreign-key delete rules

SELECT
    TABLE_NAME,
    CONSTRAINT_NAME,
    REFERENCED_TABLE_NAME,
    DELETE_RULE
FROM INFORMATION_SCHEMA.REFERENTIAL_CONSTRAINTS
WHERE CONSTRAINT_SCHEMA = 'hospital_opd_day19';


-- =====================================================
-- PART 11: DISPLAY FINAL INDEX INFORMATION
-- =====================================================

SHOW INDEX FROM appointments;

SHOW INDEX FROM doctors;


-- =====================================================
-- PART 12: DISPLAY FINAL REPORT
-- =====================================================

SELECT
    (SELECT COUNT(*) FROM patients) AS total_patients,
    (SELECT COUNT(*) FROM doctors) AS total_doctors,
    (SELECT COUNT(*) FROM appointments) AS total_appointments,
    (SELECT COUNT(*) FROM bills) AS total_bills;


-- END OF DAY 21
