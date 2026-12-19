package com.example.day30;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v2/books")
public class BookV2Controller {

    @GetMapping
    public List<BookResponse> getBooks() {
        return List.of(
                new BookResponse(1L, "Advanced Java", "James Gosling", "1234567890"),
                new BookResponse(2L, "Spring Boot", "Rod Johnson", "0987654321"),
                new BookResponse(3L, "Java Advanced", "James Gosling", "1233223232")
        );
    }
}
