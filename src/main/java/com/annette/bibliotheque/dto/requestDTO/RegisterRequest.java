package com.annette.bibliotheque.dto.requestDTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Le prénom est obligatoire")
        String firstName,
        @NotBlank(message = "Le nom est obligatoire")
        String lastName,
        @Email(message = "Format d'email invalide")
        @NotBlank(message = "L'email est obligatoire")
        String email,
        @Size(min = 6, message = "Le mot de passe doit avoir au moins 6 caractères")
        @NotBlank(message = "Le mot de passe est obligatoire")
        String password
) {
}
