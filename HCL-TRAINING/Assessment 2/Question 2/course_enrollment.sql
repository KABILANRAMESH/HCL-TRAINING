
-- =====================================================
-- ASSESSMENT 2 - QUESTION 2
-- ONLINE COURSE ENROLLMENT AND ANALYTICS MANAGEMENT SYSTEM
-- =====================================================

CREATE DATABASE IF NOT EXISTS online_course_enrollment;

USE online_course_enrollment;


-- =====================================================
-- TASK 1: CREATE FOUR TABLES
-- =====================================================

-- 1. STUDENT TABLE

CREATE TABLE students (
                          student_id INT PRIMARY KEY,
                          student_name VARCHAR(100) NOT NULL,
                          department VARCHAR(50) NOT NULL,
                          email VARCHAR(100) UNIQUE NOT NULL,
                          admission_date DATE NOT NULL
);


-- 2. COURSE TABLE

CREATE TABLE courses (
                         course_id INT PRIMARY KEY,
                         course_name VARCHAR(100) NOT NULL,
                         category VARCHAR(50) NOT NULL,
                         course_fee DECIMAL(10,2) NOT NULL,
                         CHECK (course_fee >= 0)
);


-- 3. ENROLLMENT TABLE

CREATE TABLE enrollments (
                             enrollment_id INT PRIMARY KEY,
                             student_id INT NOT NULL,
                             course_id INT NOT NULL,
                             enrollment_date DATE NOT NULL,
                             status VARCHAR(20) DEFAULT 'ENROLLED',

                             FOREIGN KEY (student_id)
                                 REFERENCES students(student_id),

                             FOREIGN KEY (course_id)
                                 REFERENCES courses(course_id),

                             CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED'))
);


-- 4. PAYMENT TABLE

CREATE TABLE payments (
                          payment_id INT PRIMARY KEY,
                          enrollment_id INT NOT NULL UNIQUE,
                          amount DECIMAL(10,2) NOT NULL,
                          payment_date DATE,
                          payment_status VARCHAR(20) DEFAULT 'PENDING',

                          FOREIGN KEY (enrollment_id)
                              REFERENCES enrollments(enrollment_id),

                          CHECK (amount >= 0),

                          CHECK (payment_status IN ('SUCCESS', 'PENDING', 'FAILED'))
);


-- Display all tables

SHOW TABLES;


-- =====================================================
-- TASK 2: INSERT STUDENT RECORDS
-- =====================================================

INSERT INTO students VALUES
                         (1, 'Arun', 'CSE', 'arun@gmail.com', '2026-06-01'),
                         (2, 'Bala', 'ECE', 'bala@gmail.com', '2026-06-02'),
                         (3, 'Charan', 'IT', 'charan@gmail.com', '2026-06-03'),
                         (4, 'Deepa', 'CSE', 'deepa@gmail.com', '2026-06-04'),
                         (5, 'Ezhil', 'ECE', 'ezhil@gmail.com', '2026-06-05'),
                         (6, 'Farhan', 'IT', 'farhan@gmail.com', '2026-06-06'),
                         (7, 'Gokul', 'CSE', 'gokul@gmail.com', '2026-06-07'),
                         (8, 'Hari', 'MECH', 'hari@gmail.com', '2026-06-08'),
                         (9, 'Indhu', 'IT', 'indhu@gmail.com', '2026-06-09'),
                         (10, 'Jeeva', 'ECE', 'jeeva@gmail.com', '2026-06-10');


-- =====================================================
-- INSERT COURSE RECORDS
-- =====================================================

INSERT INTO courses VALUES
                        (101, 'Java Programming', 'Programming', 8000.00),
                        (102, 'Database Management', 'Database', 6000.00),
                        (103, 'Web Development', 'Programming', 12000.00),
                        (104, 'Cloud Computing', 'Cloud', 18000.00),
                        (105, 'Python Programming', 'Programming', 5000.00);


-- =====================================================
-- INSERT 15 ENROLLMENT RECORDS
-- =====================================================

INSERT INTO enrollments VALUES
                            (1001, 1, 101, '2026-07-01', 'COMPLETED'),
                            (1002, 2, 101, '2026-07-02', 'ENROLLED'),
                            (1003, 3, 101, '2026-07-03', 'ENROLLED'),
                            (1004, 4, 101, '2026-07-04', 'ENROLLED'),

                            (1005, 1, 102, '2026-07-05', 'COMPLETED'),
                            (1006, 5, 102, '2026-07-06', 'ENROLLED'),
                            (1007, 6, 102, '2026-07-07', 'ENROLLED'),
                            (1008, 7, 102, '2026-07-08', 'ENROLLED'),

                            (1009, 2, 103, '2026-07-09', 'ENROLLED'),
                            (1010, 8, 103, '2026-07-10', 'COMPLETED'),
                            (1011, 9, 103, '2026-07-11', 'ENROLLED'),

                            (1012, 3, 104, '2026-07-12', 'ENROLLED'),
                            (1013, 10, 104, '2026-07-13', 'ENROLLED'),

                            (1014, 4, 105, '2026-07-14', 'COMPLETED'),
                            (1015, 5, 105, '2026-07-15', 'ENROLLED');


-- =====================================================
-- INSERT 15 PAYMENT RECORDS
-- =====================================================

INSERT INTO payments VALUES
                         (2001, 1001, 8000.00, '2026-07-01', 'SUCCESS'),
                         (2002, 1002, 8000.00, '2026-07-02', 'PENDING'),
                         (2003, 1003, 8000.00, '2026-07-03', 'SUCCESS'),
                         (2004, 1004, 8000.00, '2026-07-04', 'FAILED'),

                         (2005, 1005, 6000.00, '2026-07-05', 'SUCCESS'),
                         (2006, 1006, 6000.00, '2026-07-06', 'SUCCESS'),
                         (2007, 1007, 6000.00, '2026-07-07', 'PENDING'),
                         (2008, 1008, 6000.00, '2026-07-08', 'SUCCESS'),

                         (2009, 1009, 12000.00, '2026-07-09', 'SUCCESS'),
                         (2010, 1010, 12000.00, '2026-07-10', 'SUCCESS'),
                         (2011, 1011, 12000.00, '2026-07-11', 'FAILED'),

                         (2012, 1012, 18000.00, '2026-07-12', 'PENDING'),
                         (2013, 1013, 18000.00, '2026-07-13', 'SUCCESS'),

                         (2014, 1014, 5000.00, '2026-07-14', 'SUCCESS'),
                         (2015, 1015, 5000.00, '2026-07-15', 'PENDING');


-- Verify inserted records

SELECT * FROM students;

SELECT * FROM courses;

SELECT * FROM enrollments;

SELECT * FROM payments;


-- =====================================================
-- TASK 3: STUDENTS FROM A PARTICULAR DEPARTMENT
-- WHERE
-- =====================================================

SELECT *
FROM students
WHERE department = 'CSE';


-- =====================================================
-- TASK 4: COURSES WITH FEES BETWEEN 5000 AND 20000
-- BETWEEN
-- =====================================================

SELECT *
FROM courses
WHERE course_fee BETWEEN 5000 AND 20000;


-- =====================================================
-- TASK 5: STUDENTS ENROLLED IN MULTIPLE COURSES
-- INNER JOIN
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS total_courses
FROM students s
         INNER JOIN enrollments e
                    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;


-- =====================================================
-- TASK 6: DISPLAY ALL STUDENTS INCLUDING
-- STUDENTS WITHOUT ENROLLMENTS
-- LEFT JOIN
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    s.department,
    e.enrollment_id,
    e.course_id
FROM students s
         LEFT JOIN enrollments e
                   ON s.student_id = e.student_id
ORDER BY s.student_id;


-- =====================================================
-- TASK 7: COURSE-WISE ENROLLMENT REPORT
-- GROUP BY AND COUNT
-- =====================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM courses c
         LEFT JOIN enrollments e
                   ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


-- =====================================================
-- TASK 8: COURSES HAVING MORE THAN THREE ENROLLMENTS
-- HAVING
-- =====================================================

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM courses c
         INNER JOIN enrollments e
                    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;


-- =====================================================
-- TASK 9: TOTAL REVENUE FROM SUCCESSFUL PAYMENTS
-- SUM
-- =====================================================

SELECT
    SUM(amount) AS total_revenue
FROM payments
WHERE payment_status = 'SUCCESS';


-- =====================================================
-- TASK 10: CREATE VIEW
-- STUDENT, COURSE, ENROLLMENT AND PAYMENT DETAILS
-- =====================================================

CREATE OR REPLACE VIEW student_course_payment_view AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM students s
         INNER JOIN enrollments e
                    ON s.student_id = e.student_id
         INNER JOIN courses c
                    ON e.course_id = c.course_id
         LEFT JOIN payments p
                   ON e.enrollment_id = p.enrollment_id;


-- Display the view

SELECT *
FROM student_course_payment_view;


-- =====================================================
-- TASK 11: CREATE INDEX
-- IMPROVE STUDENT ENROLLMENT SEARCH
-- =====================================================

CREATE INDEX idx_enrollments_student_date
    ON enrollments(student_id, enrollment_date);


-- Display index

SHOW INDEX FROM enrollments;


-- Test index using EXPLAIN

EXPLAIN
SELECT *
FROM enrollments
WHERE student_id = 1;


-- =====================================================
-- TASK 12: TRANSACTION - COMMIT
-- =====================================================

START TRANSACTION;

INSERT INTO students VALUES
    (11, 'Kiran', 'CSE', 'kiran@gmail.com', '2026-07-16');

COMMIT;

SELECT *
FROM students
WHERE student_id = 11;


-- =====================================================
-- TRANSACTION - ROLLBACK
-- =====================================================

START TRANSACTION;

INSERT INTO students VALUES
    (12, 'Manoj', 'IT', 'manoj@gmail.com', '2026-07-17');

ROLLBACK;

-- Manoj should not exist after rollback

SELECT *
FROM students
WHERE student_id = 12;


-- =====================================================
-- TASK 13: STUDENTS WHO HAVE NOT COMPLETED PAYMENT
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    p.payment_status
FROM students s
         INNER JOIN enrollments e
                    ON s.student_id = e.student_id
         INNER JOIN courses c
                    ON e.course_id = c.course_id
         LEFT JOIN payments p
                   ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status <> 'SUCCESS';


-- =====================================================
-- FINAL RECORD COUNT
-- =====================================================

SELECT
    (SELECT COUNT(*) FROM students) AS total_students,
    (SELECT COUNT(*) FROM courses) AS total_courses,
    (SELECT COUNT(*) FROM enrollments) AS total_enrollments,
    (SELECT COUNT(*) FROM payments) AS total_payments;


-- END OF ASSESSMENT 2 - QUESTION 2
