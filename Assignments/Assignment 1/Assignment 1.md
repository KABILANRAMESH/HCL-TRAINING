
# Assignment 1 – Modern Java (Java 8–21)

## 1. Student Details

- Name: Kabilan R
- Assignment: 1
- Topic: Modern Java (Java 8–21)
- Language: Java 21

## 2. Problem Statement

Create a Student Management Program using modern Java features. Store at least ten students and use functional interfaces, Stream API, Optional, text blocks and switch expressions to process student information.

## 3. Approach

1. Created a Student record containing student ID, name and marks.
2. Stored ten student records in an ArrayList.
3. Used Predicate to filter students who scored 50 or above.
4. Used Function to convert student details into display strings.
5. Used Consumer to print student details.
6. Used Stream API to calculate passed students, highest mark and average mark.
7. Used Optional to search for students safely.
8. Used a text block to generate the student report.
9. Used a switch expression to assign grades.
10. Added validation for invalid IDs, names and marks.

## 4. Functional Interfaces Used

- Predicate: Tests whether a student has passed.
- Function: Converts student information into a display string.
- Consumer: Prints the student information.

## 5. Stream Operations Used

- filter(): Selects students who scored 50 or above.
- map(): Converts student marks into an integer stream.
- count(): Counts passed students.
- max(): Finds the highest mark.
- average(): Calculates the average mark.
- findFirst(): Finds a student matching the given ID.

## 6. Other Java Features

- Record: Stores student data.
- Optional: Handles missing student search results safely.
- Text blocks: Creates a readable multiline report.
- Switch expression: Maps marks to grades.
- Lambda expressions and method references: Simplify functional programming.

## 7. Sample Output

Total Students  : 10
Passed Students : 7
Failed Students : 3
Highest Mark    : 95
Average Mark    : 66.50

Student Found: Kiran
Student Not Found: 999

Boundary Tests:
Grade for 0: F
Grade for 50: E
Grade for 100: A

Invalid Input Tests:
Invalid Marks: Marks must be between 0 and 100
Invalid ID: Invalid student ID
Invalid Name: Student name cannot be empty

## 8. Test Results

| Test Case | Result |
|---|---|
| Ten student records | Passed |
| Passed student filtering | Passed |
| Highest mark calculation | Passed |
| Average calculation | Passed |
| Existing student search | Passed |
| Missing student search | Passed |
| Boundary marks | Passed |
| Invalid ID validation | Passed |
| Invalid name validation | Passed |
| Invalid marks validation | Passed |

## 9. Learning Reflection

Through this assignment, I learned how to use functional interfaces and Stream API to process collections efficiently. I also practised Optional for safe searching and modern Java features such as records, text blocks and switch expressions.

## 10. AI Assistance

AI assistance was used for guidance and code review. The program was compiled, executed and tested to verify the results.
