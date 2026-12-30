
package com.example.day32.book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(
            BookRepository bookRepository,
            AuthorRepository authorRepository
    ) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public Book create(BookRequest request) {

        Author author = authorRepository.findByName(request.author())
                .orElseGet(() ->
                        authorRepository.save(new Author(request.author()))
                );

        Book book = new Book(
                request.title(),
                author,
                request.isbn(),
                request.publishedYear(),
                LocalDateTime.now()
        );

        return bookRepository.save(book);
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Book> findAll(Pageable pageable) {
        return bookRepository.findAllWithAuthor(pageable);
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book update(Long id, BookRequest request) {

        Book book = findById(id);

        Author author = authorRepository.findByName(request.author())
                .orElseGet(() ->
                        authorRepository.save(new Author(request.author()))
                );

        book.setTitle(request.title());
        book.setAuthor(author);
        book.setIsbn(request.isbn());
        book.setPublishedYear(request.publishedYear());

        return bookRepository.save(book);
    }

    public void delete(Long id) {
        Book book = findById(id);
        bookRepository.delete(book);
    }

    @Transactional(readOnly = true)
    public List<Book> findByAuthor(String author) {
        return bookRepository.findByAuthor_NameContainingIgnoreCase(author);
    }

    @Transactional(readOnly = true)
    public List<Book> searchByTitle(String title) {
        return bookRepository.searchByTitle(title);
    }

    // Transactional borrow operation with rollback demonstration
    public Book borrowBook(Long id, boolean simulateFailure) {

        Book book = findById(id);

        if (book.isBorrowed()) {
            throw new IllegalStateException("Book is already borrowed!");
        }

        book.setBorrowed(true);
        bookRepository.save(book);

        if (simulateFailure) {
            throw new RuntimeException(
                    "Borrow failed! Rolling back transaction."
            );
        }

        return book;
    }
}
