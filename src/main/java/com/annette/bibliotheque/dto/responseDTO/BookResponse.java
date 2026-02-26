package com.annette.bibliotheque.dto.responseDTO;

public record BookResponse(
         Long id,
         String title,
         String author,
         String isbn,
         Integer totalCopies,
         Integer availableCopies,
         String description,
         boolean available
) {
}
