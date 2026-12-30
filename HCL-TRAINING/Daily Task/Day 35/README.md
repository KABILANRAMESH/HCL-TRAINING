# Day 35 – Project Build Day: Service 1

## Project Overview
Completed and reviewed the Books REST API using Spring Boot.

## Technologies
- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL
- Flyway
- Maven
- Swagger / OpenAPI
- Jakarta Validation

## Implemented Features
- Book CRUD operations.
- Author–Book entity relationship.
- Request DTO and validation.
- Repository and service layers.
- Pagination and sorting.
- Fetch Join to reduce N+1 queries.
- Transaction management using `@Transactional`.
- Borrow operation with rollback support.
- Optimistic locking using `@Version`.
- Swagger API documentation.
- Flyway database migrations.

## Code Review Checklist
- [x] Controller, service and repository separation.
- [x] DTOs instead of exposing entities directly.
- [x] Request validation.
- [x] Constructor injection.
- [x] Correct HTTP methods and status codes.
- [x] Pagination and sorting.
- [x] Transaction management.
- [x] JPA relationships.
- [x] Swagger documentation.

## Database
Database: `day35_books`

## Conclusion
Completed the first domain service with REST APIs, validation, JPA, Swagger and transaction management.