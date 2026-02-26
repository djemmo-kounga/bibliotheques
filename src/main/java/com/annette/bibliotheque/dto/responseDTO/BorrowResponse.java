package com.annette.bibliotheque.dto.responseDTO;

import com.annette.bibliotheque.model.BorrowStatus;

import java.time.LocalDateTime;

public record BorrowResponse(
        Long id,
        String userEmail,
        String bookTitle,
        String bookAuthor,
        LocalDateTime borrowedAt,
        LocalDateTime dueDate,
        LocalDateTime returnedAt,
        BorrowStatus status
) {
}
