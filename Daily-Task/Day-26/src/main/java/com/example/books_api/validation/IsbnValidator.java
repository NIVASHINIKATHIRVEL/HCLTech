package com.example.books_api.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        String isbn = value.replace("-", "").replace(" ", "");
        return isValidIsbn10(isbn) || isValidIsbn13(isbn);
    }

    private boolean isValidIsbn10(String isbn) {
        if (!isbn.matches("[0-9]{9}[0-9Xx]")) {
            return false;
        }

        int sum = 0;
        for (int index = 0; index < 10; index++) {
            int digit = index == 9 && (isbn.charAt(index) == 'X' || isbn.charAt(index) == 'x')
                ? 10
                : Character.digit(isbn.charAt(index), 10);
            sum += digit * (10 - index);
        }
        return sum % 11 == 0;
    }

    private boolean isValidIsbn13(String isbn) {
        if (!isbn.matches("[0-9]{13}")) {
            return false;
        }

        int sum = 0;
        for (int index = 0; index < 12; index++) {
            int digit = Character.digit(isbn.charAt(index), 10);
            sum += digit * (index % 2 == 0 ? 1 : 3);
        }

        int checkDigit = (10 - sum % 10) % 10;
        return checkDigit == Character.digit(isbn.charAt(12), 10);
    }
}
