CREATE TABLE books (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(120) NOT NULL,
    isbn VARCHAR(30) NOT NULL,
    published_year INT NULL,
    created_at DATETIME NOT NULL,
    CONSTRAINT pk_books PRIMARY KEY (id),
    CONSTRAINT uk_books_isbn UNIQUE (isbn)
);
