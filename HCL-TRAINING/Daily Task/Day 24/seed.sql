
USE hospital_opd;

-- 1. Insert Departments
INSERT INTO departments (department_name) VALUES
                                              ('Cardiology'),
                                              ('Neurology'),
                                              ('Orthopedics'),
                                              ('General Medicine');

-- 2. Insert Doctors
INSERT INTO doctors
(doctor_name, specialization, department_id, consultation_fee)
VALUES
    ('Dr. Ajay', 'Heart Specialist', 1, 800),
    ('Dr. Anitha', 'Neurologist', 2, 700),
    ('Dr. Aravind', 'Bone Specialist', 3, 600),
    ('Dr. Bala', 'General Physician', 4, 500),
    ('Dr. Divya', 'Cardiologist', 1, 900);

-- 3. Insert Patients
INSERT INTO patients
(patient_name, age, gender, phone)
VALUES
    ('Kumar', 35, 'Male', '9876543210'),
    ('Priya', 28, 'Female', '9876543211'),
    ('Arun', 45, 'Male', '9876543212'),
    ('Divya', 32, 'Female', '9876543213'),
    ('Ravi', 55, 'Male', '9876543214'),
    ('Meena', 40, 'Female', '9876543215'),
    ('Suresh', 50, 'Male', '9876543216'),
    ('Nisha', 25, 'Female', '9876543217'),
    ('Vijay', 60, 'Male', '9876543218'),
    ('Kavitha', 38, 'Female', '9876543219');

-- 4. Insert Appointments
INSERT INTO appointments
(patient_id, doctor_id, appointment_date, appointment_status)
VALUES
    (1, 1, '2026-12-01', 'COMPLETED'),
    (2, 2, '2026-12-02', 'COMPLETED'),
    (3, 3, '2026-12-03', 'COMPLETED'),
    (4, 1, '2026-12-04', 'BOOKED'),
    (5, 4, '2026-12-05', 'COMPLETED'),
    (6, 5, '2026-12-06', 'CANCELLED'),
    (7, 2, '2026-12-07', 'COMPLETED'),
    (8, 3, '2026-12-08', 'BOOKED'),
    (9, 4, '2026-12-09', 'COMPLETED'),
    (10, 5, '2026-12-10', 'BOOKED');

-- 5. Insert Bills
INSERT INTO bills
(appointment_id, amount, payment_status)
VALUES
    (1, 800, 'PAID'),
    (2, 700, 'PAID'),
    (3, 600, 'PAID'),
    (4, 900, 'PENDING'),
    (5, 500, 'PAID'),
    (6, 900, 'PENDING'),
    (7, 700, 'PAID'),
    (8, 600, 'PENDING'),
    (9, 500, 'PAID'),
    (10, 900, 'PENDING');

-- 6. Insert Prescriptions
INSERT INTO prescriptions
(appointment_id, medicine_name, dosage)
VALUES
    (1, 'Aspirin', 'Once daily'),
    (2, 'Neurovit', 'Twice daily'),
    (3, 'Calcium', 'Once daily'),
    (5, 'Paracetamol', 'Twice daily'),
    (7, 'Vitamin B12', 'Once daily'),
    (9, 'Vitamin D', 'Once weekly');

-- Verify inserted records
SELECT * FROM departments;
SELECT * FROM doctors;
SELECT * FROM patients;
SELECT * FROM appointments;
SELECT * FROM bills;
SELECT * FROM prescriptions;
