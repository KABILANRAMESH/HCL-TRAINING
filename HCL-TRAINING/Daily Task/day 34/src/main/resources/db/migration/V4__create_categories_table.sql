CREATE TABLE categories (
                            id BIGINT NOT NULL AUTO_INCREMENT,
                            name VARCHAR(100) NOT NULL,
                            description VARCHAR(500),
                            created_at DATETIME NOT NULL,
                            CONSTRAINT pk_categories PRIMARY KEY (id)
);