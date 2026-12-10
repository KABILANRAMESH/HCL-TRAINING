
-- =====================================================
-- DAY 22: TRANSACTIONS
-- Topics: COMMIT, ROLLBACK, ACID, SAVEPOINT,
-- Isolation Levels and SELECT FOR UPDATE
-- =====================================================

CREATE DATABASE IF NOT EXISTS transaction_lab;
USE transaction_lab;

-- =====================================================
-- 1. ACID PROPERTIES
-- =====================================================

-- Atomicity: All operations succeed or none.
-- Consistency: Database remains valid.
-- Isolation: Concurrent transactions do not interfere.
-- Durability: Committed changes are permanent.


-- =====================================================
-- 2. CREATE BANK ACCOUNTS TABLE
-- =====================================================

DROP TABLE IF EXISTS bank_accounts;

CREATE TABLE bank_accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50),
    balance DECIMAL(10,2) NOT NULL,
    CHECK (balance >= 0)
);

INSERT INTO bank_accounts VALUES
(101, 'Arun', 5000.00),
(102, 'Kumar', 3000.00);

SELECT * FROM bank_accounts;


-- =====================================================
-- 3. SUCCESSFUL BANK TRANSFER USING COMMIT
-- Transfer Rs.1000 from Arun to Kumar
-- =====================================================

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 1000
WHERE account_id = 101 AND balance >= 1000;

UPDATE bank_accounts
SET balance = balance + 1000
WHERE account_id = 102;

COMMIT;

SELECT * FROM bank_accounts;

-- Expected:
-- Arun  = 4000
-- Kumar = 4000


-- =====================================================
-- 4. FAILED BANK TRANSFER USING ROLLBACK
-- =====================================================

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 500
WHERE account_id = 101;

-- Forced failure: Negative balance is not allowed.
UPDATE bank_accounts
SET balance = -100
WHERE account_id = 102;

-- If the above statement fails, execute ROLLBACK.
ROLLBACK;

SELECT * FROM bank_accounts;

-- Expected balances remain:
-- Arun  = 4000
-- Kumar = 4000


-- =====================================================
-- 5. SAVEPOINT DEMONSTRATION
-- =====================================================

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 200
WHERE account_id = 101;

SAVEPOINT sp1;

UPDATE bank_accounts
SET balance = balance + 200
WHERE account_id = 102;

ROLLBACK TO SAVEPOINT sp1;

COMMIT;

SELECT * FROM bank_accounts;

-- The first update remains.
-- The second update is rolled back.


-- =====================================================
-- 6. AUTOCOMMIT
-- =====================================================

SELECT @@autocommit;

-- Disable automatic commit.
SET autocommit = 0;

START TRANSACTION;

UPDATE bank_accounts
SET balance = balance + 100
WHERE account_id = 101;

COMMIT;

SELECT * FROM bank_accounts;

-- Enable automatic commit again.
SET autocommit = 1;


-- =====================================================
-- 7. ISOLATION LEVELS
-- =====================================================

-- READ UNCOMMITTED
SET SESSION TRANSACTION ISOLATION LEVEL
READ UNCOMMITTED;

-- READ COMMITTED
SET SESSION TRANSACTION ISOLATION LEVEL
READ COMMITTED;

-- REPEATABLE READ (MySQL default)
SET SESSION TRANSACTION ISOLATION LEVEL
REPEATABLE READ;

-- SERIALIZABLE
SET SESSION TRANSACTION ISOLATION LEVEL
SERIALIZABLE;

SELECT @@transaction_isolation;

-- Dirty Read:
-- Reading uncommitted changes from another transaction.

-- Non-repeatable Read:
-- Reading the same row twice and getting different values.

-- Phantom Read:
-- Repeating a query and finding additional rows.


-- =====================================================
-- 8. TWO-SESSION LOST UPDATE DEMONSTRATION
-- =====================================================

-- SESSION 1:
-- START TRANSACTION;
-- SELECT balance FROM bank_accounts
-- WHERE account_id = 101;
--
-- SESSION 2:
-- START TRANSACTION;
-- SELECT balance FROM bank_accounts
-- WHERE account_id = 101;
--
-- SESSION 1:
-- UPDATE bank_accounts
-- SET balance = balance + 500
-- WHERE account_id = 101;
-- COMMIT;
--
-- SESSION 2:
-- UPDATE bank_accounts
-- SET balance = balance + 300
-- WHERE account_id = 101;
-- COMMIT;
--
-- Using application-side read-modify-write values
-- can overwrite another transaction's update.
-- Use atomic SQL updates or row locking to prevent it.


-- =====================================================
-- 9. PREVENT LOST UPDATE USING SELECT FOR UPDATE
-- =====================================================

-- SESSION 1:
-- START TRANSACTION;
-- SELECT balance FROM bank_accounts
-- WHERE account_id = 101 FOR UPDATE;
--
-- UPDATE bank_accounts
-- SET balance = balance + 500
-- WHERE account_id = 101;
--
-- COMMIT;
--
-- SESSION 2:
-- START TRANSACTION;
-- SELECT balance FROM bank_accounts
-- WHERE account_id = 101 FOR UPDATE;
--
-- UPDATE bank_accounts
-- SET balance = balance + 300
-- WHERE account_id = 101;
--
-- COMMIT;
--
-- SESSION 2 waits until SESSION 1 commits.
-- Both updates are preserved.


-- =====================================================
-- 10. HOSPITAL OPD PROJECT TRANSACTION
-- Critical operation: Appointment booking
-- =====================================================

-- Example tables for an isolated project demonstration.

DROP TABLE IF EXISTS opd_demo_appointments;
DROP TABLE IF EXISTS opd_demo_slots;

CREATE TABLE opd_demo_slots (
    slot_id INT PRIMARY KEY,
    doctor_id INT NOT NULL,
    slot_time DATETIME NOT NULL,
    is_booked BOOLEAN DEFAULT FALSE
);

CREATE TABLE opd_demo_appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    slot_id INT NOT NULL UNIQUE,
    appointment_status VARCHAR(20) DEFAULT 'BOOKED',
    FOREIGN KEY (slot_id) REFERENCES opd_demo_slots(slot_id)
);

INSERT INTO opd_demo_slots VALUES
(1, 10, '2026-12-11 10:00:00', FALSE),
(2, 10, '2026-12-11 10:30:00', FALSE);

-- Successful appointment booking.

START TRANSACTION;

SELECT slot_id, is_booked
FROM opd_demo_slots
WHERE slot_id = 1
FOR UPDATE;

UPDATE opd_demo_slots
SET is_booked = TRUE
WHERE slot_id = 1 AND is_booked = FALSE;

INSERT INTO opd_demo_appointments
(patient_id, slot_id, appointment_status)
SELECT 501, slot_id, 'BOOKED'
FROM opd_demo_slots
WHERE slot_id = 1 AND is_booked = TRUE;

COMMIT;

SELECT * FROM opd_demo_slots;
SELECT * FROM opd_demo_appointments;


-- =====================================================
-- 11. HOSPITAL OPD PROJECT ROLLBACK
-- =====================================================

START TRANSACTION;

SELECT slot_id, is_booked
FROM opd_demo_slots
WHERE slot_id = 2
FOR UPDATE;

UPDATE opd_demo_slots
SET is_booked = TRUE
WHERE slot_id = 2 AND is_booked = FALSE;

-- Forced failure: Duplicate appointment ID.
INSERT INTO opd_demo_appointments
(appointment_id, patient_id, slot_id, appointment_status)
VALUES
(1, 502, 2, 'BOOKED');

-- The duplicate primary key causes an error.
-- Execute ROLLBACK manually after the error.

ROLLBACK;

SELECT * FROM opd_demo_slots;
SELECT * FROM opd_demo_appointments;

-- Slot 2 must remain available.
-- No second appointment should be created.


-- =====================================================
-- 12. FINAL VERIFICATION
-- =====================================================

SELECT * FROM bank_accounts;

SELECT * FROM opd_demo_slots;

SELECT * FROM opd_demo_appointments;

-- END OF DAY 22
