package com.example.booksapi.mapper;

import com.example.booksapi.dto.BorrowResponse;
import com.example.booksapi.entity.BorrowRecord;

public final class BorrowMapper {

    private BorrowMapper() {
    }

    public static BorrowResponse toResponse(BorrowRecord borrow) {
        return new BorrowResponse(
            borrow.getId(),
            borrow.getBook().getId(),
            borrow.getBorrowerName(),
            borrow.getBorrowedAt());
    }
}
