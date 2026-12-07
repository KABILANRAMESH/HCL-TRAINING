# Assignment 4 – Debugging Report

## 1. Logical Defect

The `getStudentCount()` method initially contained an incorrect calculation.

Incorrect code:
```java
return students.size() + 1;
```

This caused the program to display 4 instead of the actual number of students (3).

## 2. Debugging Process

- Opened the program in IntelliJ IDEA.
- Placed a breakpoint inside the `getStudentCount()` method.
- Started the program using Debug mode.
- Inspected the `students` variable in the debugger.
- Evaluated `students.size() + 1`.
- Found that the expression returned 4.

## 3. Correction

Removed the unnecessary `+ 1`.

```java
public int getStudentCount() {
    return students.size();
}
```

## 4. Verification

- Ran `mvn test`.
- All 3 JUnit tests passed.
- The program displayed the correct student count: 3.

## 5. Stack Trace Analysis

**Sample stack trace:**

```text
Exception in thread "main" java.lang.NullPointerException:
Cannot invoke "String.toUpperCase()" because "name" is null
    at com.assignment.StackTraceDemo.main(StackTraceDemo.java:9)
```

**Analysis:**

- Exception type: NullPointerException.
- Cause: The variable `name` contains null.
- Source: Calling `toUpperCase()` on a null value.
- Next debugging step: Set a breakpoint at the indicated line and inspect the `name` variable.
- Solution: Check whether `name` is null before calling `toUpperCase()`.

## 6. Conclusion

The logical defect was identified and corrected using IntelliJ debugging tools. Maven compilation, testing and packaging were successful. Stack trace analysis helped identify the exception type, source and possible correction.
