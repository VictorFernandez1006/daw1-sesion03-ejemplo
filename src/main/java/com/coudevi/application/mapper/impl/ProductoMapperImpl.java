package com.coudevi.application.mapper.impl;

import com.coudevi.application.dto.ProductoRequestDto;
import com.coudevi.application.dto.ProductoResponseDto;
import com.coudevi.application.mapper.IProductoMapper;
import com.coudevi.domain.model.Categoria;
import com.coudevi.domain.model.Producto;

public class ProductoMapperImpl implements IProductoMapper {
    @Override
    public Producto toEntity(ProductoRequestDto productoRequestDto, Categoria categoria) {
        return Producto.builder()
                .nombre(productoRequestDto.nombre())
                .precio(productoRequestDto.precio())
                .categoria(categoria)
                .build();
    }

    @Override
    public ProductoResponseDto toDto(Producto producto) {
        return new ProductoResponseDto(producto.getId(), producto.getNombre(), producto.getPrecio(), producto.getCategoria().getId(), producto.getCategoria().getNombre());
    }
}
