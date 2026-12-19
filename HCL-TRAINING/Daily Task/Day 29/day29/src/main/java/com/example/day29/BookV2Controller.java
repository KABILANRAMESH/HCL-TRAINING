package com.example.day29;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v2/books")
public class BookV2Controller {

    @GetMapping
    public List<BookResponse> getBooks() {
        return List.of(
                new BookResponse(1L, "Advanced Java", "James Gosling"),
                new BookResponse(2L, "Spring Boot", "Rod Johnson")
        );
    }
}