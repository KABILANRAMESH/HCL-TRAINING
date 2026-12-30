# Day 34 – AI Integration (Spring Boot)

## Project Overview

This project demonstrates AI-assisted development of a Category CRUD REST API using Spring Boot.

## Technologies Used

- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL
- Flyway
- Maven
- Jakarta Validation
- REST API

## Module: Category CRUD

Implemented the following operations:

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/categories` | Create category |
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/{id}` | Get category by ID |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category |

## Features

- Entity and DTO separation
- Repository using Spring Data JPA
- Service and Controller layers
- Constructor-based dependency injection
- Request validation using `@Valid`
- Pagination and sorting
- Transaction management using `@Transactional`
- Proper HTTP status codes
- Category not-found exception handling
- Flyway V4 database migration

## Validation

- Category name cannot be blank.
- Category name cannot exceed 100 characters.
- Description cannot exceed 500 characters.

## Database

Database: `day34_books`

Flyway migration:

`V4__create_categories_table.sql`

## API Testing

All CRUD operations were tested successfully.

- Category creation – 201 Created
- Category retrieval – 200 OK
- Category update – 200 OK
- Category deletion – 204 No Content
- Empty category name – validation error

## AI Review

The generated implementation was reviewed against REST API and validation best practices.

Issues and corrections are documented in `AI-USAGE.md`.

## Conclusion

Successfully implemented and tested a Category CRUD REST API with validation, pagination, sorting, DTOs and transaction management as part of Day 34 AI Integration training.