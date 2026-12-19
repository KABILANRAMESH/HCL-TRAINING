package com.example.day29;

public record BookResponse(Long id, String title, String author) {
    public static BookResponse from(Book book) {
        return new BookResponse(book.id(), book.title(), book.author());
    }
}
