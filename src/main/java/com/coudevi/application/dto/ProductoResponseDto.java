package com.coudevi.application.dto;

import com.coudevi.domain.model.Categoria;

public record ProductoResponseDto(
        Long id,
        String nombre,
        double precio,
        Long idCategoria,
        String nombreCategoria
) {
}
