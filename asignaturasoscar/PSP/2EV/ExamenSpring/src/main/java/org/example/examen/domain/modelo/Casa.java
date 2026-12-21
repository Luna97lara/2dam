package org.example.examen.domain.modelo;

public record Casa(
        Long id,
        String nombre,
        String descripcion,
        Long usuarioId,
        String usuario,
        Direccion direccion
) {
}

