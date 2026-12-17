package com.example.books_api.validation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IsbnValidatorTest {

    private final IsbnValidator validator = new IsbnValidator();

    @Test
    void acceptsValidIsbn10AndIsbn13() {
        assertTrue(validator.isValid("0-306-40615-2", null));
        assertTrue(validator.isValid("9780547928227", null));
    }

    @Test
    void rejectsInvalidChecksumAndMalformedValues() {
        assertFalse(validator.isValid("9780547928228", null));
        assertFalse(validator.isValid("not-an-isbn", null));
    }
}
