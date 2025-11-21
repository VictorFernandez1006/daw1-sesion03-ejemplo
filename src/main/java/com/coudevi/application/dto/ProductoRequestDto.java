package com.coudevi.application.dto;

public record ProductoRequestDto(
        String nombre,
        double precio,
        Long idCategoria
) {
}
