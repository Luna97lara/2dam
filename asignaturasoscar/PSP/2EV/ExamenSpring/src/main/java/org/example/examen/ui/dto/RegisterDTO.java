package org.example.examen.ui.dto;

public record RegisterDTO(
        String username,
        String password,
        String email,
        String nombre
) {
}
