
package com.example.day30;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final ConcurrentHashMap<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public Book create(BookRequest request) {
        long id = nextId.getAndIncrement();

        Book book = new Book(id, request.title(), request.author(), request.isbn());        books.put(id, book);

        return book;
    }

    public List<Book> findAll() {
        return books.values().stream()
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public Book update(Long id, BookRequest request) {
        if (!books.containsKey(id)) {
            return null;
        }

        Book updatedBook = new Book(id, request.title(), request.author(), request.isbn());        books.put(id, updatedBook);

        return updatedBook;
    }

    // Partial update using PATCH
    public Book patch(Long id, Map<String, String> request) {

        Book existingBook = books.get(id);

        if (existingBook == null) {
            return null;
        }

        String title = request.containsKey("title")
                ? request.get("title")
                : existingBook.title();

        String author = request.containsKey("author")
                ? request.get("author")
                : existingBook.author();

        String isbn = request.containsKey("isbn")
                ? request.get("isbn")
                : existingBook.isbn();

        Book updatedBook = new Book(id, title, author, isbn);

        books.put(id, updatedBook);

        return updatedBook;
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    public List<Book> searchByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.title() != null
                        && book.title().toLowerCase().contains(title.toLowerCase()))
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }
}

