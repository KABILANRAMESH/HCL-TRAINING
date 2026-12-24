# AI Usage Log – Day 34

## Module
Category CRUD – Spring Boot

## AI Assistance
AI assistance was used to generate the initial Category CRUD implementation and review the code against REST API and validation best practices.

## Issues Identified and Fixed

| No. | Issue identified | Correction |
|---|---|---|
| 1 | Entity could be exposed directly in API responses. | Used `CategoryResponse` DTO. |
| 2 | Request validation was missing. | Added `@Valid`, `@NotBlank` and `@Size`. |
| 3 | Field injection could reduce testability. | Used constructor injection. |
| 4 | Listing all records without pagination could affect performance. | Added `Pageable`, `Page` and sorting. |
| 5 | Service methods lacked transaction management. | Added `@Transactional` and `readOnly = true` for read methods. |
| 6 | Incorrect HTTP status codes could be returned. | Used 201 for creation, 200 for retrieval/update and 204 for deletion. |
| 7 | Missing database constraints could allow invalid data. | Added NOT NULL and length constraints in the entity and Flyway migration. |
| 8 | Missing resource handling for invalid IDs. | Added `CategoryNotFoundException` for missing categories. |

## REST and Validation Checklist

- [x] DTOs used instead of exposing entities.
- [x] Correct HTTP methods and status codes.
- [x] Noun-based endpoint URLs.
- [x] Request validation using `@Valid`.
- [x] Constructor injection.
- [x] Pagination and sorting.
- [x] Transaction management.
- [x] Flyway database migration.

## Conclusion

The Category CRUD module was reviewed and corrected to follow REST API design, validation, dependency injection, pagination and transaction management practices.