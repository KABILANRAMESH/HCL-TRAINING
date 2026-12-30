
package com.example.day32.book;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest request) {
        return BookResponse.from(bookService.create(request));
    }

    // Paginated and sorted book listing
    @GetMapping
    public Page<BookResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be >= 0 and size must be between 1 and 100"
            );
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return bookService.findAll(pageable)
                .map(BookResponse::from);
    }

    @GetMapping("/{id}")
    public BookResponse findById(@PathVariable Long id) {
        return BookResponse.from(bookService.findById(id));
    }

    @PutMapping("/{id}")
    public BookResponse update(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request
    ) {
        return BookResponse.from(bookService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }

    @GetMapping("/search/author")
    public java.util.List<BookResponse> findByAuthor(
            @RequestParam String author
    ) {
        return bookService.findByAuthor(author)
                .stream()
                .map(BookResponse::from)
                .toList();
    }

    @GetMapping("/search/title")
    public java.util.List<BookResponse> searchByTitle(
            @RequestParam String title
    ) {
        return bookService.searchByTitle(title)
                .stream()
                .map(BookResponse::from)
                .toList();
    }

    @PostMapping("/{id}/borrow")
    public BookResponse borrowBook(
            @PathVariable Long id,
            @RequestParam(defaultValue = "false") boolean simulateFailure
    ) {
        return BookResponse.from(
                bookService.borrowBook(id, simulateFailure)
        );
    }
}
    