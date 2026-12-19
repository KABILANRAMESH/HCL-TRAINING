package com.example.day30;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookV1Controller {

    @GetMapping
    public List<Book> getBooks() {
        return List.of(
                new Book(1L, "Java Basics", "James Gosling", "9780306406157"),
                new Book(2L, "Spring Basics", "Rod Johnson", "9780306406158"),
                new Book(3L, "Java Advanced", "James Gosling", "9780306406159")
        );
    }
}
