package com.annette.bibliotheque.dto.requestDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Email(message = "Format d'email invalide")
        @NotBlank(message = "L'email est obligatoire")
        String email,
        @NotBlank(message = "Le mot de passe est obligatoire")
        String password
) {
}
