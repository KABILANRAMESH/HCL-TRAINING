
CREATE DATABASE IF NOT EXISTS hospital_opd;
USE hospital_opd;

-- 1. Department Table
CREATE TABLE departments (
                             department_id INT PRIMARY KEY AUTO_INCREMENT,
                             department_name VARCHAR(100) NOT NULL UNIQUE
);

-- 2. Doctor Table
CREATE TABLE doctors (
                         doctor_id INT PRIMARY KEY AUTO_INCREMENT,
                         doctor_name VARCHAR(100) NOT NULL,
                         specialization VARCHAR(100),
                         department_id INT,
                         consultation_fee DECIMAL(10,2) CHECK (consultation_fee >= 0),
                         FOREIGN KEY (department_id)
                             REFERENCES departments(department_id)
);

-- 3. Patient Table
CREATE TABLE patients (
                          patient_id INT PRIMARY KEY AUTO_INCREMENT,
                          patient_name VARCHAR(100) NOT NULL,
                          age INT CHECK (age >= 0),
                          gender VARCHAR(10),
                          phone VARCHAR(15) UNIQUE
);

-- 4. Appointment Table
CREATE TABLE appointments (
                              appointment_id INT PRIMARY KEY AUTO_INCREMENT,
                              patient_id INT NOT NULL,
                              doctor_id INT NOT NULL,
                              appointment_date DATE NOT NULL,
                              appointment_status VARCHAR(20) DEFAULT 'BOOKED',
                              FOREIGN KEY (patient_id)
                                  REFERENCES patients(patient_id),
                              FOREIGN KEY (doctor_id)
                                  REFERENCES doctors(doctor_id),
                              CHECK (appointment_status IN
                                     ('BOOKED', 'COMPLETED', 'CANCELLED'))
);

-- 5. Billing Table
CREATE TABLE bills (
                       bill_id INT PRIMARY KEY AUTO_INCREMENT,
                       appointment_id INT NOT NULL UNIQUE,
                       amount DECIMAL(10,2) NOT NULL CHECK (amount >= 0),
                       payment_status VARCHAR(20) DEFAULT 'PENDING',
                       FOREIGN KEY (appointment_id)
                           REFERENCES appointments(appointment_id),
                       CHECK (payment_status IN ('PAID', 'PENDING'))
);

-- 6. Prescription Table
CREATE TABLE prescriptions (
                               prescription_id INT PRIMARY KEY AUTO_INCREMENT,
                               appointment_id INT NOT NULL,
                               medicine_name VARCHAR(100) NOT NULL,
                               dosage VARCHAR(100),
                               FOREIGN KEY (appointment_id)
                                   REFERENCES appointments(appointment_id)
);
