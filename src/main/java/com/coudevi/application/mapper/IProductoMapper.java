package com.coudevi.application.mapper;

import com.coudevi.application.dto.ProductoRequestDto;
import com.coudevi.application.dto.ProductoResponseDto;
import com.coudevi.domain.model.Categoria;
import com.coudevi.domain.model.Producto;

public interface IProductoMapper {
    Producto toEntity(ProductoRequestDto productoRequestDto, Categoria categoria);
    ProductoResponseDto toDto(Producto producto);
}
