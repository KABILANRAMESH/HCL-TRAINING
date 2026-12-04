# Day 17 – Java 9–21 Features and Modern APIs

## Objective
To understand and implement modern Java features from Java 9 to Java 21, including records, sealed interfaces, switch expressions, pattern matching, text blocks, immutable collections and modern String methods.

## Topics Covered

1. **Records:** Created a Student record with a compact constructor and input validation.
2. **Sealed Interfaces:** Created a sealed Shape interface permitting Circle, Rectangle and Triangle.
3. **Switch Expressions:** Used pattern matching in switch to calculate the area of different shapes.
4. **Pattern Matching:** Used `instanceof` to check and access String values.
5. **Text Blocks:** Created a formatted invoice email template using multiline text.
6. **var Keyword:** Used local variable type inference.
7. **Immutable Collections:** Demonstrated `List.of()`, `Set.of()` and `Map.of()`.
8. **Exception Handling:** Demonstrated `UnsupportedOperationException` when modifying an immutable list.
9. **Modern String APIs:** Practised `isBlank()`, `strip()`, `lines()` and `repeat()`.

## Practical Implementation

**File:** `ModernJavaLab.java`

Created a Shape and Invoice Lab that calculates areas using sealed interfaces and pattern-matching switch expressions. Also demonstrated records, invoice email templates, immutable collections and modern String methods.

## Compilation and Execution

```powershell
javac --release 21 "Daily Task\Day 17\ModernJavaLab.java"
java -cp "Daily Task\Day 17" ModernJavaLab
```

## Result

Successfully implemented and executed Java 9–21 features using Java 21. All demonstrations produced the expected output without compilation or runtime errors.