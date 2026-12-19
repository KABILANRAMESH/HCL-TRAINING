package com.example.day30;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private Map<Long, Author> authors = new ConcurrentHashMap<>();

    private Map<Long, List<Book>> authorBooks = new ConcurrentHashMap<>();

    public AuthorController() {
        authors.put(1L, new Author(1L, "James Gosling"));
        authors.put(2L, new Author(2L, "Robert Martin"));
    }

    @GetMapping
    public List<Author> getAllAuthors() {
        return new ArrayList<>(authors.values());
    }

    @GetMapping("/{id}")
    public Author getAuthor(@PathVariable Long id) {
        return authors.get(id);
    }

    @GetMapping("/{id}/books")
    public List<Book> getAuthorBooks(@PathVariable Long id) {
        return authorBooks.getOrDefault(id, new ArrayList<>());
    }

    @PostMapping("/{id}/books")
    public Book addBook(
            @PathVariable Long id,
            @RequestBody Book book) {

        if (!authors.containsKey(id)) {
            throw new RuntimeException("Author not found");
        }

        authorBooks.putIfAbsent(id, new ArrayList<>());
        authorBooks.get(id).add(book);

        return book;
    }
}
