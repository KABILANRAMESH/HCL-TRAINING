-- 1. Show completed appointments together with each patient's name.
-- INNER JOIN returns appointments that have a matching patient record.
SELECT
    a.id AS appointment_id,
    p.full_name AS patient_name,
    a.appointment_date AS appointment_date,
    a.appointment_time AS appointment_time,
    a.status AS appointment_status
FROM appointments AS a
INNER JOIN patients AS p
    ON a.patient_id = p.id
WHERE a.status = 'COMPLETED';

-- 2. Count all appointments for every doctor, including doctors with none.
-- LEFT JOIN keeps every doctor; COUNT(a.id) counts only matching appointments.
SELECT
    d.id AS doctor_id,
    d.full_name AS doctor_name,
    COUNT(a.id) AS total_appointments
FROM doctors AS d
LEFT JOIN appointments AS a
    ON d.id = a.doctor_id
GROUP BY d.id, d.full_name
ORDER BY d.full_name;

-- 3. Show only doctors who have more than five appointments.
-- GROUP BY creates one row per doctor, and HAVING filters the appointment count.
SELECT
    d.id AS doctor_id,
    d.full_name AS doctor_name,
    COUNT(a.id) AS total_appointments
FROM doctors AS d
INNER JOIN appointments AS a
    ON d.id = a.doctor_id
GROUP BY d.id, d.full_name
HAVING COUNT(a.id) > 5
ORDER BY total_appointments DESC, d.full_name;