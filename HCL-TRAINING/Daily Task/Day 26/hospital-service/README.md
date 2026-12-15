# Hospital Service – Day 26

Spring Boot Fundamentals practice project.

## Requirements
- Java 21
- Maven
- Spring Boot 3.5.9

## Dependencies
- Spring Web
- Spring Boot Actuator
- Spring Boot DevTools
- Spring Boot Configuration Processor

## Run with the development profile

```powershell
.\mvnw.cmd spring-boot:run
```

The default profile is `dev`, configured in `application.yml`.

## Run with the production profile

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"
```

Or run the packaged application with:

```powershell
java -jar target\hospital-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## Test endpoints
- Hospital details: http://localhost:8080/api/hospital (dev)
- Health: http://localhost:8080/actuator/health

For the `prod` profile, the application uses port 8081.

## View the auto-configuration report

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--debug"
```

The `hospital` settings are externalized in YAML and bound to `HospitalProperties`
using `@ConfigurationProperties`.
