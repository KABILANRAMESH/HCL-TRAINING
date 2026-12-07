# Day 19 – CRUD Operations
## Hospital OPD Management System

### 1. Objective
To understand and implement CRUD operations using MySQL in the Hospital OPD Management System.

### 2. Topics Covered
- CREATE, INSERT, UPDATE and DELETE operations.
- SELECT queries with WHERE conditions.
- IN, BETWEEN and LIKE operators.
- IS NULL condition.
- ORDER BY and LIMIT clauses.
- DDL and DML commands.
- SQL data types: INT, VARCHAR, DECIMAL, DATE, DATETIME and BOOLEAN.
- Transactions using START TRANSACTION, ROLLBACK.
- Safe UPDATE and DELETE operations using WHERE conditions.

### 3. Database Details

**Database Name:** `hospital_opd_day19`

The following 10 tables were created:

1. roles
2. app_user
3. departments
4. patients
5. doctors
6. schedule_slots
7. appointments
8. consultations
9. prescription_items
10. bills

### 4. Sample Data Inserted

| Table | Records |
|---|---:|
| roles | 4 |
| app_user | 40 |
| departments | 5 |
| patients | 20 |
| doctors | 20 |
| schedule_slots | 20 |
| appointments | 20 |
| consultations | 10 |
| prescription_items | 10 |
| bills | 20 |
| **Total** | **169** |

### 5. CRUD Operations

The following operations were implemented:

- **CREATE:** Created database tables.
- **INSERT:** Inserted records into tables.
- **SELECT:** Retrieved records from tables.
- **UPDATE:** Modified doctor consultation fees.
- **DELETE:** Removed a temporary department record.

### 6. Filtering and Sorting

Implemented 12 SQL queries covering:

1. BETWEEN – Filter doctors by consultation fee.
2. LIKE – Search patients by name.
3. IN – Filter doctors by department.
4. Greater than – Find doctors with fees above 500.
5. LIKE – Search patients containing Kumar.
6. IN – Filter patients by address.
7. WHERE – Find booked appointments.
8. IS NULL – Find unpaid bills.
9. ORDER BY ASC – Sort doctors by consultation fee.
10. ORDER BY DESC and LIMIT – Find the five highest consultation fees.
11. BETWEEN – Filter patients by date of birth.
12. JOIN – Display doctor names with department names and consultation fees.

### 7. Transaction Handling

Practiced transaction handling using:

- START TRANSACTION
- UPDATE
- DELETE
- ROLLBACK

Verified that changes were undone using ROLLBACK.

### 8. DDL and DML Practice

Created a temporary `practice_table` and performed:

- CREATE TABLE
- INSERT
- SELECT
- UPDATE
- DELETE
- DROP TABLE

### 9. Files Created

- `Day 19.md` – Documentation
- `schema.sql` – Database and table creation
- `seed.sql` – Sample data insertion
- `queries.sql` – CRUD and filtering queries

### 10. Execution Result

All SQL scripts were executed successfully in MySQL Workbench.

- All 10 tables were created successfully.
- Sample records were inserted successfully.
- CRUD operations were executed successfully.
- All 12 filtering and sorting queries returned results.
- Transaction rollback was verified.
- DDL and DML practice was completed.

**Status: Day 19 Completed Successfully.**
