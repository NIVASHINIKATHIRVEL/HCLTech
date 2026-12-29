package com.example.booksapi.logging;

import java.util.regex.Pattern;

public final class EmailMasker {

    private static final Pattern EMAIL =
            Pattern.compile("(?i)[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}");

    private EmailMasker() {}

    public static String mask(String message) {
        return EMAIL.matcher(message).replaceAll("[REDACTED_EMAIL]");
    }
}
