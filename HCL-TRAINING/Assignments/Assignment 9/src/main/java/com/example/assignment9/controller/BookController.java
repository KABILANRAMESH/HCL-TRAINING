
package com.example.assignment9.controller;

import com.example.assignment9.service.BookService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String getBook() {
        return bookService.getBook();
    }

    @GetMapping("/validate")
    public String validateBook(@RequestParam String title) {
        bookService.validateBook(title);
        return "Book is valid";
    }
}
