package org.example.examen.domain.modelo;

import lombok.With;

@With
public record Usuario(
    Long id,
    String username,
    String password,
    String email,
    String nombre,
    String codigoActivacion,
    Boolean activado
) {



}
