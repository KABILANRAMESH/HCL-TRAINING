
# Day 18 – Relational Database Concepts

## 1. Objective

- Understand relational database concepts and RDBMS.
- Learn primary, candidate and foreign keys.
- Understand 1:1, 1:N and M:N relationships.
- Perform database normalisation from 1NF to 3NF.
- Design an ER diagram for the Hospital OPD Management System.

---

## 2. Relational Database Concepts

A Relational Database Management System (RDBMS) stores data in tables consisting of rows and columns.

### Important Keys

| Key | Description |
|---|---|
| Primary Key | Uniquely identifies each record in a table. |
| Candidate Key | A column or combination of columns that can uniquely identify a record. |
| Foreign Key | Connects one table to another table. |

### Types of Relationships

1. **One-to-One (1:1):** One record in a table is related to one record in another table.
2. **One-to-Many (1:N):** One record is related to multiple records.
3. **Many-to-Many (M:N):** Multiple records are related to multiple records. A junction table is used to implement this relationship.

---

## 3. Normalisation Workshop

### Problem: College Registrations

Consider a spreadsheet named `college_registrations` containing student, course, faculty and fee details.

### Original Flat Table

| Student_ID | Student_Name | Course_ID | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---|---|---:|
| S01 | Arun | C01 | Java | F01 | Kumar | 5000 |
| S01 | Arun | C02 | DBMS | F02 | Priya | 4000 |
| S02 | Kiran | C01 | Java | F01 | Kumar | 5000 |
| S03 | Priya | C02 | DBMS | F02 | Priya | 4000 |

**Problems:**

- Student details are repeated.
- Course and faculty information are duplicated.
- Updating data in multiple rows can cause inconsistencies.
- Inserting or deleting records may result in data loss.

### 3.1 First Normal Form (1NF)

Rules:

- Each column must contain atomic (single) values.
- No repeating groups or multiple values in a cell.
- Each row must be uniquely identifiable.

The original table has atomic values. We use a composite primary key consisting of `Student_ID` and `Course_ID`.

**Primary Key:** (Student_ID, Course_ID)

### 3.2 Second Normal Form (2NF)

Rules:

- The table must already satisfy 1NF.
- Every non-key attribute must depend on the entire primary key.
- Partial dependencies must be removed.

In the original table:

- Student_Name depends only on Student_ID.
- Course_Name, Faculty_ID, Faculty_Name and Fee depend only on Course_ID.

Therefore, divide the table into three tables.

**Students**

| Student_ID (PK) | Student_Name |
|---|---|
| S01 | Arun |
| S02 | Kiran |
| S03 | Priya |

**Courses**

| Course_ID (PK) | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---:|
| C01 | Java | F01 | Kumar | 5000 |
| C02 | DBMS | F02 | Priya | 4000 |

**Registrations**

| Student_ID (PK, FK) | Course_ID (PK, FK) |
|---|---|
| S01 | C01 |
| S01 | C02 |
| S02 | C01 |
| S03 | C02 |

### 3.3 Third Normal Form (3NF)

Rules:

- The table must already satisfy 2NF.
- There must be no transitive dependency.
- Non-key attributes must depend only on the primary key.

In the Courses table:

- Course_ID determines Faculty_ID.
- Faculty_ID determines Faculty_Name.

Therefore, Faculty_Name has a transitive dependency on Course_ID.

To remove it, create a separate Faculty table.

**Faculties**

| Faculty_ID (PK) | Faculty_Name |
|---|---|
| F01 | Kumar |
| F02 | Priya |

**Final Courses Table**

| Course_ID (PK) | Course_Name | Faculty_ID (FK) | Fee |
|---|---|---|---:|
| C01 | Java | F01 | 5000 |
| C02 | DBMS | F02 | 4000 |

**Final 3NF Tables**

1. Students(Student_ID, Student_Name)
2. Faculties(Faculty_ID, Faculty_Name)
3. Courses(Course_ID, Course_Name, Faculty_ID, Fee)
4. Registrations(Student_ID, Course_ID)

### Normalised Database ER Diagram

```mermaid
erDiagram
    STUDENTS ||--o{ REGISTRATIONS : makes
    COURSES ||--o{ REGISTRATIONS : includes
    FACULTIES ||--o{ COURSES : teaches

    STUDENTS {
        string student_id PK
        string student_name
    }

    FACULTIES {
        string faculty_id PK
        string faculty_name
    }

    COURSES {
        string course_id PK
        string course_name
        string faculty_id FK
        decimal fee
    }

    REGISTRATIONS {
        string student_id PK, FK
        string course_id PK, FK
    }
```

---

## 4. Database Anomalies

| Anomaly | Explanation |
|---|---|
| Insertion Anomaly | Cannot insert course details independently without registration data in the original design. |
| Update Anomaly | Faculty or course details must be updated in multiple rows. |
| Deletion Anomaly | Deleting the last registration for a course may also remove its course information. |

**Normalisation reduces duplication and prevents these anomalies.**

---

## 5. RDBMS vs NoSQL

| RDBMS | NoSQL |
|---|---|
| Stores data in tables. | Stores data as documents, key-value pairs, graphs, etc. |
| Uses structured schemas. | Often supports flexible schemas. |
| Supports relationships using keys. | Relationships are handled differently depending on the database. |
| Commonly uses SQL. | Query methods depend on the database. |
| Suitable for structured and transactional data. | Useful for flexible, large-scale or varied data models. |

**Examples:**

- RDBMS: MySQL, PostgreSQL, Oracle.
- NoSQL: MongoDB, Cassandra, Redis.

---

## 6. Hospital OPD Management System – ER Diagram

The following ER diagram represents the core entities and their relationships in the Hospital OPD Management System.

```mermaid
erDiagram
    ROLE ||--o{ APP_USER : assigned_to
    APP_USER ||--o| PATIENT : has
    APP_USER ||--o| DOCTOR : has
    DEPARTMENT ||--o{ DOCTOR : contains
    DOCTOR ||--o{ SCHEDULE_SLOT : creates
    PATIENT ||--o{ APPOINTMENT : books
    SCHEDULE_SLOT ||--o{ APPOINTMENT : allocated_to
    APPOINTMENT ||--o| CONSULTATION : has
    CONSULTATION ||--o{ PRESCRIPTION_ITEM : contains
    APPOINTMENT ||--o| BILL : generates

    ROLE {
        int role_id PK
        string role_name
    }

    APP_USER {
        int user_id PK
        int role_id FK
        string username
        string password
    }

    PATIENT {
        int patient_id PK
        int user_id FK
        string patient_name
    }

    DOCTOR {
        int doctor_id PK
        int user_id FK
        int department_id FK
        string doctor_name
    }

    DEPARTMENT {
        int department_id PK
        string department_name
    }

    SCHEDULE_SLOT {
        int slot_id PK
        int doctor_id FK
        datetime start_time
        datetime end_time
    }

    APPOINTMENT {
        int appointment_id PK
        int patient_id FK
        int slot_id FK
        string status
    }

    CONSULTATION {
        int consultation_id PK
        int appointment_id FK
        string notes
    }

    PRESCRIPTION_ITEM {
        int item_id PK
        int consultation_id FK
        string medicine_name
        string dosage
    }

    BILL {
        int bill_id PK
        int appointment_id FK
        decimal amount
        string payment_status
    }
```

### Relationship Explanation

| Relationship | Cardinality |
|---|---|
| Role → App User | 1:N |
| App User → Patient | 1:0..1 |
| App User → Doctor | 1:0..1 |
| Department → Doctor | 1:N |
| Doctor → Schedule Slot | 1:N |
| Patient → Appointment | 1:N |
| Schedule Slot → Appointment | 1:N over time |
| Appointment → Consultation | 1:0..1 |
| Consultation → Prescription Item | 1:N |
| Appointment → Bill | 1:0..1 |

*Note: The diagram assumes each appointment references one schedule slot. A slot may be associated with multiple appointments over time if it is reused after cancellation or completion. Active double-booking should be prevented.*

---

## 7. Keys and Design Justification

- Each entity has a primary key to uniquely identify records.
- Foreign keys maintain relationships between tables.
- `role_id` connects users with their roles.
- `department_id` connects doctors with departments.
- `patient_id` and `slot_id` connect appointments with patients and schedules.
- Separate consultation, prescription and billing tables avoid storing unrelated information together.
- One-to-one relationships should be enforced using unique foreign keys.

### Normalisation Benefits

1. Reduces duplicate data.
2. Prevents insertion, update and deletion anomalies.
3. Improves data consistency.
4. Maintains data integrity through keys.
5. Makes database maintenance easier.

---

## 8. Conclusion

In this task, I studied relational database concepts, keys and relationships. I converted a flat college registration table into 3NF by removing partial and transitive dependencies. I also designed an ER diagram for the Hospital OPD Management System, showing the core entities, keys and cardinalities.

The final design follows 3NF principles and provides a structured foundation for database implementation.
