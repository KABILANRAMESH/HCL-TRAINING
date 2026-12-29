# Assignment 9 - Logging and Monitoring

Starter Spring Boot project for the HCL Assignment 9.

## Technologies
- Java 21
- Spring Boot 4.0.1
- Maven
- Spring Web
- Spring Boot Actuator
- SLF4J / Logback (provided by Spring Boot logging starter)

## Run
Open this folder in IntelliJ IDEA, wait for Maven to load, then run
`Assignment9Application.java`.

Alternatively, from this folder run:

```powershell
.\mvnw.cmd spring-boot:run
```

Test:
- http://localhost:8080/
- http://localhost:8080/actuator/health

This is the starter project. The correlation ID filter, validation and
service-failure logging, sanitized sample log, and monitoring checklist
will be added during the assignment steps.
