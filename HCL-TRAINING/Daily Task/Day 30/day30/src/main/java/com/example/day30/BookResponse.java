package com.example.day30;

public record BookResponse(Long id, String title, String author, String isbn) {

    public static BookResponse from(Book book) {
        return new BookResponse(
                book.id(),
                book.title(),
                book.author(),
                book.isbn()
        );
    }
}