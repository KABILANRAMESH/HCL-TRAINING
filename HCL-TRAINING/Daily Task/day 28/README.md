# Day 28 – RESTful API Development

This is a complete Spring Boot practice project for the Books REST API.

## Requirements
- JDK 25
- Maven (the Maven wrapper can be added by IntelliJ, or use installed Maven)
- IntelliJ IDEA

## Open in IntelliJ
1. Extract this ZIP.
2. In IntelliJ, choose **File → Open**.
3. Select the extracted `day28-spring-boot-project` folder (the folder containing `pom.xml`).
4. Wait for Maven to finish loading.
5. Open `src/main/java/com/example/day28/Day28Application.java` and click Run.

The application runs at `http://localhost:8080`.

## API endpoints

| Method | URL | Purpose | Expected status |
|---|---|---|---|
| POST | `/api/books` | Create a book | 201 Created |
| GET | `/api/books` | Get all books | 200 OK |
| GET | `/api/books/{id}` | Get one book | 200 OK or 404 Not Found |
| PUT | `/api/books/{id}` | Update a book | 200 OK or 404 Not Found |
| DELETE | `/api/books/{id}` | Delete a book | 204 No Content or 404 Not Found |
| GET | `/api/books/search?title=java` | Search by title | 200 OK |

## Example POST body
```json
{
  "title": "Java Basics",
  "author": "K. Kumar"
}
```

A successful POST returns `201 Created` and a `Location` response header such as `/api/books/1`.

## Postman
Import `Postman/Books-API-Collection.json` into Postman. The collection uses `baseUrl` set to `http://localhost:8080`.

## Important
The service stores books in memory using a ConcurrentHashMap. Data is cleared when the application stops. This is intentional for this REST API exercise; it is not the PostgreSQL database used by the Hospital OPD project.
