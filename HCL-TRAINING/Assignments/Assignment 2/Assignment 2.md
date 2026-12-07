# Assignment 2 – Modern Java (8–21)

## 1. Objective

To process student information using the Java Stream API, Optional, Text Blocks and Switch Expressions.

## 2. Stream API Operations

- **filter():** Filters students who scored 50 or above.
- **count():** Calculates the number of passed students.
- **mapToInt():** Converts student marks into an integer stream.
- **max():** Finds the highest mark.
- **average():** Calculates the average mark.
- **findFirst():** Finds the first student matching the given ID.

## 3. Optional

Optional is used to safely handle student searches.

- Student ID 103: Student Found – Kiran.
- Student ID 999: Student Not Found.

This avoids directly handling a missing student as a null value.

## 4. Text Blocks

Text blocks (`"""`) are used to create a readable, multiline student report. The `formatted()` method inserts calculated values into the report.

## 5. Switch Expression

A switch expression maps marks to grades:

| Marks | Grade |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| 50–59 | E |
| Below 50 | F |

## 6. Sample Results

- Total Students: 10
- Passed Students: 7
- Failed Students: 3
- Highest Mark: 95
- Average Mark: 66.50

## 7. Test Results

| Test Case | Result |
|---|---|
| Passed student count | Passed |
| Highest mark | Passed |
| Average mark | Passed |
| Existing student search | Passed |
| Missing student search | Passed |
| Boundary grade tests | Passed |

## 8. Learning Reflection

Through this assignment, I learned how to use Stream API operations to process collections and calculate results. I also practised Optional for safe searching, text blocks for readable reports and switch expressions for grade mapping.

## 9. AI Assistance

AI assistance was used for guidance and code review. The program was compiled and executed to verify the results.