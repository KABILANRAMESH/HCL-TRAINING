
package com.example.day30;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Create Book
    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest request) {
        Book createdBook = bookService.create(request);

        return ResponseEntity
                .created(URI.create("/api/books/" + createdBook.id()))
                .body(BookResponse.from(createdBook));
    }

    // Get All Books - JSON and XML
    @GetMapping(produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        List<BookResponse> response = bookService.findAll().stream()
                .map(BookResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

    // Get Book By ID - JSON and XML
    @GetMapping(value = "/{id}", produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        Book book = bookService.findById(id);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(BookResponse.from(book));
    }

    // Update Complete Book using PUT
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        Book book = bookService.update(id, request);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(BookResponse.from(book));
    }

    // Partial Update using PATCH
    @PatchMapping(value = "/{id}", produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<BookResponse> patchBook(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        Book updatedBook = bookService.patch(id, request);

        if (updatedBook == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(BookResponse.from(updatedBook));
    }

    // Delete Book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        boolean deleted = bookService.delete(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // Search Books - JSON and XML
    @GetMapping(value = "/search", produces = {
            "application/json",
            "application/xml"
    })
    public ResponseEntity<List<BookResponse>> searchBooks(
            @RequestParam String title) {

        List<BookResponse> response = bookService.searchByTitle(title).stream()
                .map(BookResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }
}

