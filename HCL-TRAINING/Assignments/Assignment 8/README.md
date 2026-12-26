# Assignment 8 - Backend Testing and Code Quality

## Technologies
Java 21, Spring Boot, JUnit 5, Mockito, MockMvc, H2, JaCoCo and Checkstyle.

## Grading rules
- 0–49: Fail
- 50–74: Pass
- 75–100: Distinction
- Outside 0–100: Invalid marks

## Tests
- Parameterized boundary tests: 0, 49, 50, 74, 75, 100.
- Invalid marks: -1 and 101.
- Mockito verifies saving a valid student and not saving an invalid student.
- Standalone MockMvc tests verify HTTP 200 and 400 responses.

## Commands
Run from the project root:
```
mvn clean test
mvn checkstyle:checkstyle
```
Reports are generated under target/surefire-reports, target/site/jacoco and target/reports/checkstyle.html (plus checkstyle result files).

## Results

- Total tests: 12
- Passed: 12
- Failed: 0
- Errors: 0
- Skipped: 0
- Build status: SUCCESS
- JaCoCo instruction coverage: 82%
- JaCoCo branch coverage: 100%
- Checkstyle errors: 0
- Checkstyle warnings: 98
- Checkstyle info: 0

## Coverage interpretation
JaCoCo shows which lines and branches were executed by tests. High coverage does not prove correctness, complete requirements, absence of defects, or performance.
## Quality and Defect Summary

All 12 automated tests passed successfully.

- Grade boundary values were verified.
- Invalid marks were rejected.
- Mockito verified repository interactions.
- MockMvc verified HTTP 200 and 400 responses.
- No functional failures were observed during testing.

### Checkstyle Findings

| Rule | Warnings |
|---|---:|
| Indentation | 82 |
| Import ordering | 10 |
| Missing class Javadoc | 5 |
| Missing method Javadoc | 1 |
| Total | 98 |

All findings were classified as low-priority
formatting, import ordering and documentation issues.

The scan reported zero errors. Passing tests and
coverage do not guarantee that the application is
completely defect-free.
## Submission
Copy generated reports into reports/ and update the results above after running the commands. Do not commit target/.
