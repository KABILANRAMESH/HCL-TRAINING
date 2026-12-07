
-- ASSIGNMENT 5: SQL AND DATABASE

-- 1. CREATE DATABASE
CREATE DATABASE StudentCourseDB;
USE StudentCourseDB;

-- 2. CREATE STUDENT TABLE
CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         student_name VARCHAR(50) NOT NULL,
                         department VARCHAR(30),
                         age INT,
                         email VARCHAR(100)
) ENGINE=InnoDB;

-- 3. CREATE COURSE TABLE
CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(50) NOT NULL,
                        instructor VARCHAR(50),
                        credits INT
) ENGINE=InnoDB;

-- 4. CREATE ENROLLMENT TABLE
CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT,
                            course_id INT,
                            marks DECIMAL(5,2),
                            enrollment_date DATE,
                            FOREIGN KEY (student_id) REFERENCES Student(student_id),
                            FOREIGN KEY (course_id) REFERENCES Course(course_id)
) ENGINE=InnoDB;

-- 5. INSERT STUDENT RECORDS
INSERT INTO Student VALUES
                        (1, 'Arun', 'CSE', 21, 'arun@gmail.com'),
                        (2, 'Bala', 'ECE', 22, 'bala@gmail.com'),
                        (3, 'Charan', 'IT', 20, 'charan@gmail.com'),
                        (4, 'Divya', 'CSE', 21, 'divya@gmail.com'),
                        (5, 'Ezhil', 'ECE', 22, 'ezhil@gmail.com'),
                        (6, 'Gokul', 'IT', 21, 'gokul@gmail.com'),
                        (7, 'Hari', 'MECH', 23, 'hari@gmail.com'),
                        (8, 'Indhu', 'CSE', 20, 'indhu@gmail.com'),
                        (9, 'Karthik', 'ECE', 22, 'karthik@gmail.com'),
                        (10, 'Lokesh', 'IT', 21, 'lokesh@gmail.com');

-- 6. INSERT COURSE RECORDS
INSERT INTO Course VALUES
                       (101, 'Java', 'Ramesh', 4),
                       (102, 'Database', 'Suresh', 3),
                       (103, 'Python', 'Kumar', 4),
                       (104, 'Networking', 'Raj', 3),
                       (105, 'Web Development', 'Priya', 4);

-- 7. INSERT ENROLLMENT RECORDS
INSERT INTO Enrollment VALUES
                           (1, 1, 101, 85, '2026-12-01'),
                           (2, 1, 102, 90, '2026-12-01'),
                           (3, 2, 101, 78, '2026-12-02'),
                           (4, 2, 103, 82, '2026-12-02'),
                           (5, 3, 102, 88, '2026-12-03'),
                           (6, 3, 104, 75, '2026-12-03'),
                           (7, 4, 101, 92, '2026-12-03'),
                           (8, 4, 105, 95, '2026-12-04'),
                           (9, 5, 103, 80, '2026-12-04'),
                           (10, 5, 102, 86, '2026-12-04'),
                           (11, 6, 104, 89, '2026-12-05'),
                           (12, 6, 105, 91, '2026-12-05'),
                           (13, 7, 101, 70, '2026-12-05'),
                           (14, 8, 103, 94, '2026-12-06'),
                           (15, 9, 105, 87, '2026-12-06');

-- 8. WHERE QUERY
SELECT * FROM Student
WHERE department = 'CSE';

-- 9. IN QUERY
SELECT * FROM Student
WHERE department IN ('CSE', 'ECE');

-- 10. BETWEEN QUERY
SELECT * FROM Student
WHERE age BETWEEN 20 AND 22;

-- 11. LIKE QUERY
SELECT * FROM Student
WHERE student_name LIKE 'A%';

-- 12. INNER JOIN
SELECT
    Student.student_id,
    Student.student_name,
    Course.course_name,
    Enrollment.marks
FROM Student
         INNER JOIN Enrollment
                    ON Student.student_id = Enrollment.student_id
         INNER JOIN Course
                    ON Enrollment.course_id = Course.course_id;

-- 13. LEFT JOIN
SELECT
    Student.student_id,
    Student.student_name,
    Course.course_name
FROM Student
         LEFT JOIN Enrollment
                   ON Student.student_id = Enrollment.student_id
         LEFT JOIN Course
                   ON Enrollment.course_id = Course.course_id;

-- 14. GROUP BY AND AVG
SELECT
    Course.course_name,
    COUNT(Enrollment.student_id) AS total_students,
    AVG(Enrollment.marks) AS average_marks
FROM Course
         LEFT JOIN Enrollment
                   ON Course.course_id = Enrollment.course_id
GROUP BY Course.course_id, Course.course_name;

-- 15. GROUP BY WITH HAVING
SELECT
    Course.course_name,
    COUNT(Enrollment.student_id) AS total_students,
    AVG(Enrollment.marks) AS average_marks
FROM Course
         LEFT JOIN Enrollment
                   ON Course.course_id = Enrollment.course_id
GROUP BY Course.course_id, Course.course_name
HAVING COUNT(Enrollment.student_id) >= 2;

-- 16. TRANSACTION WITH COMMIT
START TRANSACTION;

INSERT INTO Student VALUES
    (11, 'Manoj', 'CSE', 22, 'manoj@gmail.com');

COMMIT;

SELECT * FROM Student WHERE student_id = 11;

-- 17. TRANSACTION WITH ROLLBACK
START TRANSACTION;

INSERT INTO Student VALUES
    (12, 'Naveen', 'IT', 21, 'naveen@gmail.com');

ROLLBACK;

SELECT * FROM Student WHERE student_id = 12;
