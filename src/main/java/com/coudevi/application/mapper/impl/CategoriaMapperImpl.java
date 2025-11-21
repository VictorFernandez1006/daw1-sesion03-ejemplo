package com.coudevi.application.mapper.impl;

import com.coudevi.application.dto.CategoriaRequestDto;
import com.coudevi.application.dto.CategoriaResponseDto;
import com.coudevi.application.mapper.ICategoriaMapper;
import com.coudevi.domain.model.Categoria;

public class CategoriaMapperImpl implements ICategoriaMapper {
    @Override
    public Categoria toEntity(CategoriaRequestDto categoriaRequestDto) {
        return Categoria.builder()
                .nombre(categoriaRequestDto.nombre())
                .build();
    }

    @Override
    public CategoriaResponseDto toDto(Categoria categoria) {
        return new CategoriaResponseDto(categoria.getId(), categoria.getNombre());
    }
}
