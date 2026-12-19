package com.example.day29;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookV1Controller {

    @GetMapping
    public List<Book> getBooks() {
        return List.of(
                new Book(1L, "Java Basics", "James Gosling"),
                new Book(2L, "Spring Basics", "Rod Johnson")
        );
    }
}