package com.annette.bibliotheque.dto.requestDTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank(message = "Le titre est obligatoire")
        String title,
        @NotBlank(message = "L'auteur est ovligatoire")
        String author,
        @NotBlank(message = "L'ISBN est obligatoire")
        String isbn,
        @NotNull(message = "Le nombre d'exemplaires est obligatoire")
        @Min(value = 1, message = "Il faut au moins 1 exemplaire")
        Integer totalCopies,
        String description
) {
}
