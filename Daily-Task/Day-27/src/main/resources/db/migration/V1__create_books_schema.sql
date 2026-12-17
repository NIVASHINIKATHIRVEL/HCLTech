CREATE TABLE authors (
    author_id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (author_id),
    INDEX idx_authors_name (name)
) ENGINE=InnoDB;

CREATE TABLE books (
    book_id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    isbn VARCHAR(17) NOT NULL,
    author_id BIGINT NOT NULL,
    total_copies INT NOT NULL DEFAULT 1,
    available_copies INT NOT NULL DEFAULT 1,
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (book_id),
    CONSTRAINT uk_books_isbn UNIQUE (isbn),
    CONSTRAINT fk_books_author FOREIGN KEY (author_id)
        REFERENCES authors (author_id),
    CONSTRAINT chk_books_total_copies CHECK (total_copies >= 1),
    CONSTRAINT chk_books_available_copies
        CHECK (available_copies >= 0 AND available_copies <= total_copies),
    INDEX idx_books_title (title),
    INDEX idx_books_author_id (author_id)
) ENGINE=InnoDB;

CREATE TABLE borrow_records (
    borrow_id BIGINT NOT NULL AUTO_INCREMENT,
    book_id BIGINT NOT NULL,
    borrower_name VARCHAR(120) NOT NULL,
    borrowed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (borrow_id),
    CONSTRAINT fk_borrow_records_book FOREIGN KEY (book_id)
        REFERENCES books (book_id),
    INDEX idx_borrow_records_book (book_id)
) ENGINE=InnoDB;
