
# Day 33 - Spring Data JPA Part 2

## Concepts Covered

- One-to-Many relationship between Author and Book.
- Many-to-One relationship between Book and Author.
- Cascade operations.
- Lazy fetching.
- Pagination using Pageable and Page.
- Sorting using Sort.
- Fetch Join to avoid N+1 query problem.
- Transaction management using @Transactional.
- Transaction rollback on failure.
- Optimistic locking using @Version.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/books | Create book |
| GET | /api/books | Get all books |
| GET | /api/books/page | Paginated and sorted books |
| GET | /api/books/{id} | Get book |
| PUT | /api/books/{id} | Update book |
| DELETE | /api/books/{id} | Delete book |
| POST | /api/books/{id}/borrow | Borrow book |
| GET | /api/books/search/author | Search by author |
| GET | /api/books/search/title | Search by title |

## Pagination Example

/api/books/page?page=0&size=5&sortBy=title&direction=asc

## Transaction Rollback Demo

/api/books/1/borrow?simulateFailure=true

The simulated exception causes the transaction to roll back.

## Optimistic Locking

The Book entity uses @Version to detect concurrent updates.
