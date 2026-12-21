package org.example.examen.domain.modelo;

public record Direccion(
        Long id,
        String calle,
        String numero,
        String ciudad,
        String provincia,
        String codigoPostal,
        String pais
) {
}

