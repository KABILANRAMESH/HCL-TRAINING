
-- DAY 20: HOSPITAL OPD PROJECT REPORTS
USE hospital_opd_day19;

-- REPORT 1: Total appointments handled by each doctor
SELECT
    d.doctor_id,
    d.doctor_name,
    COUNT(a.appointment_id) AS total_appointments
FROM doctors d
         LEFT JOIN schedule_slots s
                   ON d.doctor_id = s.doctor_id
         LEFT JOIN appointments a
                   ON s.slot_id = a.slot_id
GROUP BY d.doctor_id, d.doctor_name;


-- REPORT 2: Total revenue collected by each department
SELECT
    dep.department_name,
    SUM(b.amount) AS total_revenue
FROM departments dep
         JOIN doctors d
              ON dep.department_id = d.department_id
         JOIN schedule_slots s
              ON d.doctor_id = s.doctor_id
         JOIN appointments a
              ON s.slot_id = a.slot_id
         JOIN bills b
              ON a.appointment_id = b.appointment_id
WHERE b.payment_status = 'PAID'
GROUP BY dep.department_id, dep.department_name;


-- REPORT 3: Patient appointment history
SELECT
    p.patient_name,
    a.appointment_id,
    d.doctor_name,
    a.appointment_date,
    a.status
FROM patients p
         JOIN appointments a
              ON p.patient_id = a.patient_id
         JOIN schedule_slots s
              ON a.slot_id = s.slot_id
         JOIN doctors d
              ON s.doctor_id = d.doctor_id
ORDER BY p.patient_name, a.appointment_date;


-- REPORT 4: Doctors who handled more than 2 appointments
SELECT
    d.doctor_name,
    COUNT(a.appointment_id) AS total_appointments
FROM doctors d
         JOIN schedule_slots s
              ON d.doctor_id = s.doctor_id
         JOIN appointments a
              ON s.slot_id = a.slot_id
GROUP BY d.doctor_id, d.doctor_name
HAVING COUNT(a.appointment_id) > 2;


-- REPORT 5: Number of prescribed medicines handled by each doctor
SELECT
    d.doctor_name,
    COUNT(pi.item_id) AS total_prescriptions
FROM doctors d
         JOIN schedule_slots s
              ON d.doctor_id = s.doctor_id
         JOIN appointments a
              ON s.slot_id = a.slot_id
         JOIN consultations c
              ON a.appointment_id = c.appointment_id
         LEFT JOIN prescription_items pi
                   ON c.consultation_id = pi.consultation_id
GROUP BY d.doctor_id, d.doctor_name;
