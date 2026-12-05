\# Day 18 – Relational Database Concepts



\## 1. Objective



\- Understand relational database concepts and RDBMS.

\- Learn primary, candidate and foreign keys.

\- Understand 1:1, 1:N and M:N relationships.

\- Perform database normalisation from 1NF to 3NF.

\- Design an ER diagram for the Hospital OPD Management System.



\---



\## 2. Relational Database Concepts



A Relational Database Management System (RDBMS) stores data in tables consisting of rows and columns.



\### Important Keys



| Key | Description |

|---|---|

| Primary Key | Uniquely identifies each record in a table. |

| Candidate Key | A column or combination of columns that can uniquely identify a record. |

| Foreign Key | Connects one table to another table. |



\### Types of Relationships



1\. \*\*One-to-One (1:1):\*\* One record in a table is related to one record in another table.

2\. \*\*One-to-Many (1:N):\*\* One record is related to multiple records.

3\. \*\*Many-to-Many (M:N):\*\* Multiple records are related to multiple records. A junction table is used to implement this relationship.



\---



\## 3. Normalisation Workshop



\### Problem: College Registrations



Consider a spreadsheet named `college\_registrations` containing student, course, faculty and fee details.



\### Original Flat Table



| Student\_ID | Student\_Name | Course\_ID | Course\_Name | Faculty\_ID | Faculty\_Name | Fee |

|---|---|---|---|---|---|---:|

| S01 | Arun | C01 | Java | F01 | Kumar | 5000 |

| S01 | Arun | C02 | DBMS | F02 | Priya | 4000 |

| S02 | Kiran | C01 | Java | F01 | Kumar | 5000 |

| S03 | Priya | C02 | DBMS | F02 | Priya | 4000 |



\*\*Problems:\*\*

\- Student details are repeated.

\- Course and faculty information are duplicated.

\- Updating data in multiple rows can cause inconsistencies.

\- Inserting or deleting records may result in data loss.



\### 3.1 First Normal Form (1NF)



Rules:

\- Each column must contain atomic (single) values.

\- No repeating groups or multiple values in a cell.

\- Each row must be uniquely identifiable.



The original table has atomic values. We use a composite primary key consisting of `Student\_ID` and `Course\_ID`.



\*\*Primary Key:\*\* (Student\_ID, Course\_ID)



\### 3.2 Second Normal Form (2NF)



Rules:

\- The table must already satisfy 1NF.

\- Every non-key attribute must depend on the entire primary key.

\- Partial dependencies must be removed.



In the original table:

\- Student\_Name depends only on Student\_ID.

\- Course\_Name, Faculty\_ID, Faculty\_Name and Fee depend only on Course\_ID.



Therefore, divide the table into three tables.



\*\*Students\*\*



| Student\_ID (PK) | Student\_Name |

|---|---|

| S01 | Arun |

| S02 | Kiran |

| S03 | Priya |



\*\*Courses\*\*



| Course\_ID (PK) | Course\_Name | Faculty\_ID | Faculty\_Name | Fee |

|---|---|---|---|---:|

| C01 | Java | F01 | Kumar | 5000 |

| C02 | DBMS | F02 | Priya | 4000 |



\*\*Registrations\*\*



| Student\_ID (PK, FK) | Course\_ID (PK, FK) |

|---|---|

| S01 | C01 |

| S01 | C02 |

| S02 | C01 |

| S03 | C02 |



\### 3.3 Third Normal Form (3NF)



Rules:

\- The table must already satisfy 2NF.

\- There must be no transitive dependency.

\- Non-key attributes must depend only on the primary key.



In the Courses table:

\- Course\_ID determines Faculty\_ID.

\- Faculty\_ID determines Faculty\_Name.



Therefore, Faculty\_Name has a transitive dependency on Course\_ID.



To remove it, create a separate Faculty table.



\*\*Faculties\*\*



| Faculty\_ID (PK) | Faculty\_Name |

|---|---|

| F01 | Kumar |

| F02 | Priya |



\*\*Final Courses Table\*\*



| Course\_ID (PK) | Course\_Name | Faculty\_ID (FK) | Fee |

|---|---|---|---:|

| C01 | Java | F01 | 5000 |

| C02 | DBMS | F02 | 4000 |



\*\*Final 3NF Tables\*\*

1\. Students(Student\_ID, Student\_Name)

2\. Faculties(Faculty\_ID, Faculty\_Name)

3\. Courses(Course\_ID, Course\_Name, Faculty\_ID, Fee)

4\. Registrations(Student\_ID, Course\_ID)



\### Normalised Database ER Diagram



```mermaid

erDiagram

&#x20;   STUDENTS ||--o{ REGISTRATIONS : makes

&#x20;   COURSES ||--o{ REGISTRATIONS : includes

&#x20;   FACULTIES ||--o{ COURSES : teaches



&#x20;   STUDENTS {

&#x20;       string Student\_ID PK

&#x20;       string Student\_Name

&#x20;   }

&#x20;   FACULTIES {

&#x20;       string Faculty\_ID PK

&#x20;       string Faculty\_Name

&#x20;   }

&#x20;   COURSES {

&#x20;       string Course\_ID PK

&#x20;       string Course\_Name

&#x20;       string Faculty\_ID FK

&#x20;       decimal Fee

&#x20;   }

&#x20;   REGISTRATIONS {

&#x20;       string Student\_ID PK, FK

&#x20;       string Course\_ID PK, FK

&#x20;   }

```



\---



\## 4. Database Anomalies



| Anomaly | Explanation |

|---|---|

| Insertion Anomaly | Cannot insert course details independently without registration data in the original design. |

| Update Anomaly | Faculty or course details must be updated in multiple rows. |

| Deletion Anomaly | Deleting the last registration for a course may also remove its course information. |



\*\*Normalisation reduces duplication and prevents these anomalies.\*\*



\---



\## 5. RDBMS vs NoSQL



| RDBMS | NoSQL |

|---|---|

| Stores data in tables. | Stores data as documents, key-value pairs, graphs, etc. |

| Uses structured schemas. | Often supports flexible schemas. |

| Supports relationships using keys. | Relationships are handled differently depending on the database. |

| Commonly uses SQL. | Query methods depend on the database. |

| Suitable for structured and transactional data. | Useful for flexible, large-scale or varied data models. |



\*\*Examples:\*\*

\- RDBMS: MySQL, PostgreSQL, Oracle.

\- NoSQL: MongoDB, Cassandra, Redis.



\---



\## 6. Hospital OPD Management System – ER Diagram



The following ER diagram represents the core entities and their relationships in the Hospital OPD Management System.



```mermaid

erDiagram

&#x20;   ROLE ||--o{ APP\_USER : assigned\_to

&#x20;   APP\_USER ||--o| PATIENT : has

&#x20;   APP\_USER ||--o| DOCTOR : has

&#x20;   DEPARTMENT ||--o{ DOCTOR : contains

&#x20;   DOCTOR ||--o{ SCHEDULE\_SLOT : creates

&#x20;   PATIENT ||--o{ APPOINTMENT : books

&#x20;   SCHEDULE\_SLOT ||--o{ APPOINTMENT : allocated\_to

&#x20;   APPOINTMENT ||--o| CONSULTATION : has

&#x20;   CONSULTATION ||--o{ PRESCRIPTION\_ITEM : contains

&#x20;   APPOINTMENT ||--o| BILL : generates



&#x20;   ROLE {

&#x20;       int role\_id PK

&#x20;       string role\_name

&#x20;   }

&#x20;   APP\_USER {

&#x20;       int user\_id PK

&#x20;       int role\_id FK

&#x20;       string username

&#x20;       string password

&#x20;   }

&#x20;   PATIENT {

&#x20;       int patient\_id PK

&#x20;       int user\_id FK

&#x20;       string patient\_name

&#x20;   }

&#x20;   DOCTOR {

&#x20;       int doctor\_id PK

&#x20;       int user\_id FK

&#x20;       int department\_id FK

&#x20;       string doctor\_name

&#x20;   }

&#x20;   DEPARTMENT {

&#x20;       int department\_id PK

&#x20;       string department\_name

&#x20;   }

&#x20;   SCHEDULE\_SLOT {

&#x20;       int slot\_id PK

&#x20;       int doctor\_id FK

&#x20;       datetime start\_time

&#x20;       datetime end\_time

&#x20;   }

&#x20;   APPOINTMENT {

&#x20;       int appointment\_id PK

&#x20;       int patient\_id FK

&#x20;       int slot\_id FK

&#x20;       string status

&#x20;   }

&#x20;   CONSULTATION {

&#x20;       int consultation\_id PK

&#x20;       int appointment\_id FK

&#x20;       string notes

&#x20;   }

&#x20;   PRESCRIPTION\_ITEM {

&#x20;       int item\_id PK

&#x20;       int consultation\_id FK

&#x20;       string medicine\_name

&#x20;       string dosage

&#x20;   }

&#x20;   BILL {

&#x20;       int bill\_id PK

&#x20;       int appointment\_id FK

&#x20;       decimal amount

&#x20;       string payment\_status

&#x20;   }

```



\### Relationship Explanation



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



\*Note: The diagram assumes each appointment references one schedule slot. A slot may be associated with multiple appointments over time if it is reused after cancellation or completion. Active double-booking should be prevented.\*



\---



\## 7. Keys and Design Justification



\- Each entity has a primary key to uniquely identify records.

\- Foreign keys maintain relationships between tables.

\- `role\_id` connects users with their roles.

\- `department\_id` connects doctors with departments.

\- `patient\_id` and `slot\_id` connect appointments with patients and schedules.

\- Separate consultation, prescription and billing tables avoid storing unrelated information together.

\- One-to-one relationships should be enforced using unique foreign keys.



\### Normalisation Benefits



1\. Reduces duplicate data.

2\. Prevents insertion, update and deletion anomalies.

3\. Improves data consistency.

4\. Maintains data integrity through keys.

5\. Makes database maintenance easier.



\---



\## 8. Conclusion



In this task, I studied relational database concepts, keys and relationships. I converted a flat college registration table into 3NF by removing partial and transitive dependencies. I also designed an ER diagram for the Hospital OPD Management System, showing the core entities, keys and cardinalities.



The final design follows 3NF principles and provides a structured foundation for database implementation.

