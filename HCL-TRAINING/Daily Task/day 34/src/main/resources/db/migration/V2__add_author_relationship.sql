
CREATE TABLE authors (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         name VARCHAR(150) NOT NULL,
                         CONSTRAINT pk_authors PRIMARY KEY (id),
                         CONSTRAINT uk_authors_name UNIQUE (name)
);

INSERT INTO authors (name)
SELECT DISTINCT author
FROM books;

ALTER TABLE books
    ADD COLUMN author_id BIGINT;

UPDATE books b
    JOIN authors a ON b.author = a.name
    SET b.author_id = a.id;

ALTER TABLE books
    MODIFY COLUMN author_id BIGINT NOT NULL;

ALTER TABLE books
    ADD CONSTRAINT fk_books_author
        FOREIGN KEY (author_id) REFERENCES authors(id);

ALTER TABLE books
DROP COLUMN author;
