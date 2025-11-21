package com.coudevi.application.mapper;

import com.coudevi.application.dto.CategoriaRequestDto;
import com.coudevi.application.dto.CategoriaResponseDto;
import com.coudevi.domain.model.Categoria;

public interface ICategoriaMapper {
    Categoria toEntity(CategoriaRequestDto categoriaRequestDto);
    CategoriaResponseDto toDto(Categoria categoria);
}
