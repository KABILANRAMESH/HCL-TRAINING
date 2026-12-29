
package com.example.assignment9.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private static final Logger logger =
            LoggerFactory.getLogger(BookService.class);

    public String getBook() {
        logger.info("Fetching book details");
        return "Book details retrieved successfully";
    }

    public void validateBook(String title) {
        if (title == null || title.isBlank()) {
            logger.warn("Book validation failed: Invalid title");
            throw new IllegalArgumentException("Book title is required");
        }

        logger.info("Book validation successful");
    }
}
