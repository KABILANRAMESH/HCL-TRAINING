# Day 24 – Assessment 2: SQL Checkpoint

## Objective
To demonstrate SQL database design, data manipulation, querying and transaction management using the Hospital OPD & Appointment Management System.

## Database
**Database Name:** `hospital_opd`

### Tables Created
1. `departments` – Stores hospital department details.
2. `doctors` – Stores doctor information and consultation fees.
3. `patients` – Stores patient details.
4. `appointments` – Manages patient appointments.
5. `bills` – Stores billing and payment information.
6. `prescriptions` – Stores prescribed medicines and dosage details.

## Files Included

| File | Description |
|---|---|
| schema.sql | Creates database tables with constraints. |
| seed.sql | Inserts sample hospital records. |
| queries.sql | Contains 10 business queries, constraint tests and transaction examples. |

## SQL Concepts Covered

- Database Normalisation (1NF, 2NF, 3NF)
- Primary Key and Foreign Key
- UNIQUE, CHECK, NOT NULL and DEFAULT constraints
- INNER JOIN, LEFT JOIN and RIGHT JOIN
- Aggregate Functions (COUNT, SUM, AVG)
- GROUP BY and HAVING
- Subqueries
- COMMIT, ROLLBACK and SAVEPOINT

## Execution Steps

1. Open MySQL Workbench.
2. Execute `schema.sql` to create the database and tables.
3. Execute `seed.sql` to insert sample records.
4. Execute `queries.sql` to perform the 10 business queries.
5. Verify the query outputs and transaction results.

## Expected Records

| Table | Records |
|---|---:|
| Departments | 4 |
| Doctors | 5 |
| Patients | 10 |
| Appointments | 10 |
| Bills | 10 |
| Prescriptions | 6 |

## Assessment
**Assessment:** 2 – SQL Checkpoint  
**Duration:** 2.5 Hours  
**Maximum Marks:** 100

**Project:** Hospital OPD & Appointment Management System