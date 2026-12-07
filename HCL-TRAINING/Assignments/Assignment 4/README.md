# Assignment 4 — Maven, IDE, and Debugging

## Student Details
- **Name:** KABILAN R
- **Register Number:**
- **Department:** ECE
- **College:** Bannari Amman Institute of Technology

## Problem Statement
Create a Maven-based Java project using the standard directory structure, add an external dependency, execute Maven build phases, debug a logical defect using IDE debugging tools, and analyse a stack trace.

## Approach
1. Created a Java Maven project using the standard directory structure.
2. Configured Java 21 in IntelliJ IDEA.
3. Added JUnit 5 as an external dependency.
4. Implemented a Student Management application.
5. Created unit tests to verify application functionality.
6. Used IntelliJ breakpoints and variable inspection to identify a logical defect.
7. Analysed a sample NullPointerException stack trace.

## External Dependency
- **Dependency:** JUnit 5
- **Purpose:** Used to write and execute automated unit tests.
- **Why required:** It helps verify program behaviour and detect errors through repeatable tests.

## Implementation
Implemented a Student Management application with the following features:
- Add students.
- Display all students.
- Search for a student.
- Count the total number of students.

Created three JUnit test cases:
- Test adding a student.
- Test searching for a student.
- Test adding multiple students and checking the count.

## Maven Commands and Results

Executed the following commands from the folder containing `pom.xml`:

| Command | Result |
|---|---|
| `mvn compile` | BUILD SUCCESS |
| `mvn test` | BUILD SUCCESS – 3 tests passed |
| `mvn package` | BUILD SUCCESS |

Generated JAR file:
`target/assignment-4-1.0-SNAPSHOT.jar`

## Debugging Evidence

**Logical defect:**

The original method contained an incorrect calculation:

```java
return students.size() + 1;
```

The program displayed 4 instead of the actual count of 3.

**Debugging process:**
- Placed a breakpoint in `getStudentCount()`.
- Started IntelliJ Debug mode.
- Inspected the `students` variable.
- Confirmed that the list contained 3 students.
- Evaluated `students.size() + 1`, which returned 4.

**Correction:**

```java
public int getStudentCount() {
    return students.size();
}
```

After correction, the program displayed the correct count of 3.

**Stack Trace Analysis:**

- Exception: `NullPointerException`
- Cause: Calling `toUpperCase()` on a null String variable.
- Next debugging step: Inspect the variable at the line indicated in the stack trace.
- Solution: Check whether the variable is null before calling its methods.

## Learning Reflection

Through this assignment, I learned:
- Maven project structure and dependency management.
- Maven compile, test, and package phases.
- Writing unit tests using JUnit 5.
- Using breakpoints and variable inspection in IntelliJ IDEA.
- Identifying and correcting logical defects.
- Understanding Java exceptions and analysing stack traces.
