# Student Management REST API

HCL Assignment 6 — Spring Core, Spring Boot, and REST.

## Requirements
- Java 21
- Maven
- MySQL 8
- IntelliJ IDEA (or another Java IDE)

## Project structure
- `controller` — REST API endpoints
- `service` — business logic
- `repository` — database access
- `entity` — JPA database entity
- `dto` — request/response data transfer objects
- `exception` — centralized exception handling

## Before running
1. Create the database in MySQL:
   ```sql
   CREATE DATABASE student_management;
   ```
2. Open `src/main/resources/application.properties`.
3. Replace `YOUR_MYSQL_PASSWORD` with your MySQL password.
4. Reload Maven dependencies in IntelliJ.
5. Run `StudentManagementApplication`.

## Planned API
- `GET /api/students`
- `GET /api/students/{id}`
- `POST /api/students`
- `PUT /api/students/{id}`
- `PATCH /api/students/{id}`
- `DELETE /api/students/{id}`

## Swagger UI
After OpenAPI is configured and the application starts:
`http://localhost:8080/swagger-ui/index.html`

The package files are starter placeholders. The API implementation will be added during the assignment.
