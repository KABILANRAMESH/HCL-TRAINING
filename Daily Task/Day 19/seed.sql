
USE hospital_opd_day19;

-- 1. Insert Roles
INSERT INTO roles (role_id, role_name) VALUES
                                           (1, 'ADMIN'),
                                           (2, 'DOCTOR'),
                                           (3, 'PATIENT'),
                                           (4, 'RECEPTIONIST');

-- 2. Insert Departments
INSERT INTO departments (department_id, department_name, description) VALUES
                                                                          (1, 'Cardiology', 'Heart and blood vessel treatment'),
                                                                          (2, 'Neurology', 'Brain and nervous system treatment'),
                                                                          (3, 'Orthopedics', 'Bone and joint treatment'),
                                                                          (4, 'Dermatology', 'Skin treatment'),
                                                                          (5, 'Pediatrics', 'Child healthcare');

-- 3. Insert 40 Users
-- First 20 users are patients; next 20 are doctors
INSERT INTO app_user
(user_id, role_id, username, password_hash, email)
VALUES
    (1, 3, 'patient01', 'hash001', 'patient01@example.com'),
    (2, 3, 'patient02', 'hash002', 'patient02@example.com'),
    (3, 3, 'patient03', 'hash003', 'patient03@example.com'),
    (4, 3, 'patient04', 'hash004', 'patient04@example.com'),
    (5, 3, 'patient05', 'hash005', 'patient05@example.com'),
    (6, 3, 'patient06', 'hash006', 'patient06@example.com'),
    (7, 3, 'patient07', 'hash007', 'patient07@example.com'),
    (8, 3, 'patient08', 'hash008', 'patient08@example.com'),
    (9, 3, 'patient09', 'hash009', 'patient09@example.com'),
    (10, 3, 'patient10', 'hash010', 'patient10@example.com'),
    (11, 3, 'patient11', 'hash011', 'patient11@example.com'),
    (12, 3, 'patient12', 'hash012', 'patient12@example.com'),
    (13, 3, 'patient13', 'hash013', 'patient13@example.com'),
    (14, 3, 'patient14', 'hash014', 'patient14@example.com'),
    (15, 3, 'patient15', 'hash015', 'patient15@example.com'),
    (16, 3, 'patient16', 'hash016', 'patient16@example.com'),
    (17, 3, 'patient17', 'hash017', 'patient17@example.com'),
    (18, 3, 'patient18', 'hash018', 'patient18@example.com'),
    (19, 3, 'patient19', 'hash019', 'patient19@example.com'),
    (20, 3, 'patient20', 'hash020', 'patient20@example.com'),
    (21, 2, 'doctor01', 'hash021', 'doctor01@example.com'),
    (22, 2, 'doctor02', 'hash022', 'doctor02@example.com'),
    (23, 2, 'doctor03', 'hash023', 'doctor03@example.com'),
    (24, 2, 'doctor04', 'hash024', 'doctor04@example.com'),
    (25, 2, 'doctor05', 'hash025', 'doctor05@example.com'),
    (26, 2, 'doctor06', 'hash026', 'doctor06@example.com'),
    (27, 2, 'doctor07', 'hash027', 'doctor07@example.com'),
    (28, 2, 'doctor08', 'hash028', 'doctor08@example.com'),
    (29, 2, 'doctor09', 'hash029', 'doctor09@example.com'),
    (30, 2, 'doctor10', 'hash030', 'doctor10@example.com'),
    (31, 2, 'doctor11', 'hash031', 'doctor11@example.com'),
    (32, 2, 'doctor12', 'hash032', 'doctor12@example.com'),
    (33, 2, 'doctor13', 'hash033', 'doctor13@example.com'),
    (34, 2, 'doctor14', 'hash034', 'doctor14@example.com'),
    (35, 2, 'doctor15', 'hash035', 'doctor15@example.com'),
    (36, 2, 'doctor16', 'hash036', 'doctor16@example.com'),
    (37, 2, 'doctor17', 'hash037', 'doctor17@example.com'),
    (38, 2, 'doctor18', 'hash038', 'doctor18@example.com'),
    (39, 2, 'doctor19', 'hash039', 'doctor19@example.com'),
    (40, 2, 'doctor20', 'hash040', 'doctor20@example.com');

-- 4. Insert 20 Patients
INSERT INTO patients
(patient_id, user_id, patient_name, date_of_birth, gender, phone, address)
VALUES
    (1, 1, 'Arun Kumar', '2000-05-12', 'Male', '9876500001', 'Salem'),
    (2, 2, 'Priya Devi', '1999-08-20', 'Female', '9876500002', 'Namakkal'),
    (3, 3, 'Ramesh Kumar', '1998-03-15', 'Male', '9876500003', 'Erode'),
    (4, 4, 'Anitha Raj', '2001-01-25', 'Female', '9876500004', 'Salem'),
    (5, 5, 'Karthik S', '2000-11-10', 'Male', '9876500005', 'Coimbatore'),
    (6, 6, 'Divya M', '1999-06-18', 'Female', '9876500006', 'Namakkal'),
    (7, 7, 'Gokul Raj', '2002-02-14', 'Male', '9876500007', 'Erode'),
    (8, 8, 'Harini P', '2000-09-09', 'Female', '9876500008', 'Salem'),
    (9, 9, 'Ajay Kumar', '1998-12-22', 'Male', '9876500009', 'Tiruppur'),
    (10, 10, 'Kavya R', '2001-04-05', 'Female', '9876500010', 'Namakkal'),
    (11, 11, 'Lokesh B', '2000-07-17', 'Male', '9876500011', 'Salem'),
    (12, 12, 'Meena S', '1999-10-30', 'Female', '9876500012', 'Erode'),
    (13, 13, 'Naveen Kumar', '2002-06-11', 'Male', '9876500013', 'Coimbatore'),
    (14, 14, 'Sneha V', '2000-03-28', 'Female', '9876500014', 'Namakkal'),
    (15, 15, 'Aravind R', '1998-09-16', 'Male', '9876500015', 'Salem'),
    (16, 16, 'Tharun M', '2001-12-02', 'Male', '9876500016', 'Erode'),
    (17, 17, 'Uma Devi', '1999-02-19', 'Female', '9876500017', 'Tiruppur'),
    (18, 18, 'Vijay S', '2000-08-08', 'Male', '9876500018', 'Salem'),
    (19, 19, 'Charan K', '2002-05-21', 'Male', '9876500019', 'Namakkal'),
    (20, 20, 'Farhan A', '2001-11-13', 'Male', '9876500020', 'Coimbatore');

-- 5. Insert 20 Doctors
INSERT INTO doctors
(doctor_id, user_id, department_id, doctor_name, specialization, consultation_fee)
VALUES
    (1, 21, 1, 'Dr. Kumar', 'Cardiology', 600.00),
    (2, 22, 2, 'Dr. Priya', 'Neurology', 700.00),
    (3, 23, 3, 'Dr. Raj', 'Orthopedics', 500.00),
    (4, 24, 4, 'Dr. Anitha', 'Dermatology', 450.00),
    (5, 25, 5, 'Dr. Bala', 'Pediatrics', 400.00),
    (6, 26, 1, 'Dr. Charan', 'Cardiology', 650.00),
    (7, 27, 2, 'Dr. Divya', 'Neurology', 750.00),
    (8, 28, 3, 'Dr. Farhan', 'Orthopedics', 550.00),
    (9, 29, 4, 'Dr. Gokul', 'Dermatology', 500.00),
    (10, 30, 5, 'Dr. Harini', 'Pediatrics', 450.00),
    (11, 31, 1, 'Dr. Ajay', 'Cardiology', 600.00),
    (12, 32, 2, 'Dr. Kavya', 'Neurology', 700.00),
    (13, 33, 3, 'Dr. Lokesh', 'Orthopedics', 500.00),
    (14, 34, 4, 'Dr. Meena', 'Dermatology', 475.00),
    (15, 35, 5, 'Dr. Naveen', 'Pediatrics', 425.00),
    (16, 36, 1, 'Dr. Sneha', 'Cardiology', 625.00),
    (17, 37, 2, 'Dr. Aravind', 'Neurology', 725.00),
    (18, 38, 3, 'Dr. Tharun', 'Orthopedics', 525.00),
    (19, 39, 4, 'Dr. Uma', 'Dermatology', 475.00),
    (20, 40, 5, 'Dr. Vijay', 'Pediatrics', 450.00);

-- 6. Insert 20 Schedule Slots
INSERT INTO schedule_slots
(slot_id, doctor_id, start_time, end_time, is_available)
VALUES
    (1, 1, '2026-12-08 09:00:00', '2026-12-08 09:30:00', FALSE),
    (2, 2, '2026-12-08 09:30:00', '2026-12-08 10:00:00', FALSE),
    (3, 3, '2026-12-08 10:00:00', '2026-12-08 10:30:00', FALSE),
    (4, 4, '2026-12-08 10:30:00', '2026-12-08 11:00:00', FALSE),
    (5, 5, '2026-12-08 11:00:00', '2026-12-08 11:30:00', FALSE),
    (6, 6, '2026-12-09 09:00:00', '2026-12-09 09:30:00', FALSE),
    (7, 7, '2026-12-09 09:30:00', '2026-12-09 10:00:00', FALSE),
    (8, 8, '2026-12-09 10:00:00', '2026-12-09 10:30:00', FALSE),
    (9, 9, '2026-12-09 10:30:00', '2026-12-09 11:00:00', FALSE),
    (10, 10, '2026-12-09 11:00:00', '2026-12-09 11:30:00', FALSE),
    (11, 11, '2026-12-10 09:00:00', '2026-12-10 09:30:00', FALSE),
    (12, 12, '2026-12-10 09:30:00', '2026-12-10 10:00:00', FALSE),
    (13, 13, '2026-12-10 10:00:00', '2026-12-10 10:30:00', FALSE),
    (14, 14, '2026-12-10 10:30:00', '2026-12-10 11:00:00', FALSE),
    (15, 15, '2026-12-10 11:00:00', '2026-12-10 11:30:00', FALSE),
    (16, 16, '2026-12-11 09:00:00', '2026-12-11 09:30:00', FALSE),
    (17, 17, '2026-12-11 09:30:00', '2026-12-11 10:00:00', FALSE),
    (18, 18, '2026-12-11 10:00:00', '2026-12-11 10:30:00', FALSE),
    (19, 19, '2026-12-11 10:30:00', '2026-12-11 11:00:00', FALSE),
    (20, 20, '2026-12-11 11:00:00', '2026-12-11 11:30:00', FALSE);

-- 7. Insert 20 Appointments
INSERT INTO appointments
(appointment_id, patient_id, slot_id, appointment_date, status)
VALUES
    (1, 1, 1, '2026-12-08 09:00:00', 'BOOKED'),
    (2, 2, 2, '2026-12-08 09:30:00', 'BOOKED'),
    (3, 3, 3, '2026-12-08 10:00:00', 'BOOKED'),
    (4, 4, 4, '2026-12-08 10:30:00', 'BOOKED'),
    (5, 5, 5, '2026-12-08 11:00:00', 'BOOKED'),
    (6, 6, 6, '2026-12-09 09:00:00', 'BOOKED'),
    (7, 7, 7, '2026-12-09 09:30:00', 'BOOKED'),
    (8, 8, 8, '2026-12-09 10:00:00', 'BOOKED'),
    (9, 9, 9, '2026-12-09 10:30:00', 'BOOKED'),
    (10, 10, 10, '2026-12-09 11:00:00', 'BOOKED'),
    (11, 11, 11, '2026-12-10 09:00:00', 'BOOKED'),
    (12, 12, 12, '2026-12-10 09:30:00', 'BOOKED'),
    (13, 13, 13, '2026-12-10 10:00:00', 'BOOKED'),
    (14, 14, 14, '2026-12-10 10:30:00', 'BOOKED'),
    (15, 15, 15, '2026-12-10 11:00:00', 'BOOKED'),
    (16, 16, 16, '2026-12-11 09:00:00', 'BOOKED'),
    (17, 17, 17, '2026-12-11 09:30:00', 'BOOKED'),
    (18, 18, 18, '2026-12-11 10:00:00', 'BOOKED'),
    (19, 19, 19, '2026-12-11 10:30:00', 'BOOKED'),
    (20, 20, 20, '2026-12-11 11:00:00', 'BOOKED');

-- 8. Insert 10 Consultations
INSERT INTO consultations
(consultation_id, appointment_id, consultation_notes, diagnosis)
VALUES
    (1, 1, 'Patient reported chest discomfort.', 'Mild chest pain'),
    (2, 2, 'Patient reported frequent headaches.', 'Migraine'),
    (3, 3, 'Patient reported knee pain.', 'Joint inflammation'),
    (4, 4, 'Patient reported skin irritation.', 'Skin allergy'),
    (5, 5, 'Child reported fever and cough.', 'Viral fever'),
    (6, 6, 'Patient reported tiredness.', 'General weakness'),
    (7, 7, 'Patient reported dizziness.', 'Vertigo'),
    (8, 8, 'Patient reported back pain.', 'Muscle strain'),
    (9, 9, 'Patient reported itching.', 'Dermatitis'),
    (10, 10, 'Child reported throat pain.', 'Throat infection');

-- 9. Insert 10 Prescription Items
INSERT INTO prescription_items
(item_id, consultation_id, medicine_name, dosage, duration)
VALUES
    (1, 1, 'Aspirin', '75 mg once daily', '5 days'),
    (2, 2, 'Paracetamol', '500 mg twice daily', '3 days'),
    (3, 3, 'Ibuprofen', '200 mg twice daily', '5 days'),
    (4, 4, 'Cetirizine', '10 mg once daily', '3 days'),
    (5, 5, 'Paracetamol Syrup', 'As prescribed', '3 days'),
    (6, 6, 'Vitamin B Complex', 'Once daily', '7 days'),
    (7, 7, 'Betahistine', '8 mg twice daily', '5 days'),
    (8, 8, 'Pain Relief Gel', 'Apply twice daily', '5 days'),
    (9, 9, 'Calamine Lotion', 'Apply as directed', '5 days'),
    (10, 10, 'Throat Lozenges', 'As prescribed', '3 days');

-- 10. Insert 20 Bills
INSERT INTO bills
(bill_id, appointment_id, amount, payment_status, payment_date)
VALUES
    (1, 1, 600.00, 'PAID', '2026-12-08 09:40:00'),
    (2, 2, 700.00, 'PENDING', NULL),
    (3, 3, 500.00, 'PAID', '2026-12-08 10:40:00'),
    (4, 4, 450.00, 'PENDING', NULL),
    (5, 5, 400.00, 'PAID', '2026-12-08 11:40:00'),
    (6, 6, 650.00, 'PENDING', NULL),
    (7, 7, 750.00, 'PAID', '2026-12-09 10:40:00'),
    (8, 8, 550.00, 'PENDING', NULL),
    (9, 9, 500.00, 'PAID', '2026-12-09 11:40:00'),
    (10, 10, 450.00, 'PENDING', NULL),
    (11, 11, 600.00, 'PAID', '2026-12-10 09:40:00'),
    (12, 12, 700.00, 'PENDING', NULL),
    (13, 13, 500.00, 'PAID', '2026-12-10 10:40:00'),
    (14, 14, 475.00, 'PENDING', NULL),
    (15, 15, 425.00, 'PAID', '2026-12-10 11:40:00'),
    (16, 16, 625.00, 'PENDING', NULL),
    (17, 17, 725.00, 'PAID', '2026-12-11 10:40:00'),
    (18, 18, 525.00, 'PENDING', NULL),
    (19, 19, 475.00, 'PAID', '2026-12-11 11:40:00'),
    (20, 20, 450.00, 'PENDING', NULL);

-- 11. Verify inserted row counts
SELECT COUNT(*) AS total_roles FROM roles;
SELECT COUNT(*) AS total_users FROM app_user;
SELECT COUNT(*) AS total_departments FROM departments;
SELECT COUNT(*) AS total_patients FROM patients;
SELECT COUNT(*) AS total_doctors FROM doctors;
SELECT COUNT(*) AS total_schedule_slots FROM schedule_slots;
SELECT COUNT(*) AS total_appointments FROM appointments;
SELECT COUNT(*) AS total_consultations FROM consultations;
SELECT COUNT(*) AS total_prescription_items FROM prescription_items;
SELECT COUNT(*) AS total_bills FROM bills;
