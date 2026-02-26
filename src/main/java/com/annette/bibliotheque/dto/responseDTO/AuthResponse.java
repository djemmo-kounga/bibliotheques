package com.annette.bibliotheque.dto.responseDTO;

import com.annette.bibliotheque.model.Role;

public record AuthResponse(
        String token,
        String email,
        String firstName,
        Role role
) {
}
