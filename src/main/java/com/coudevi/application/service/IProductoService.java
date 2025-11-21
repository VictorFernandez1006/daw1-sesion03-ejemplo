package com.coudevi.application.service;

import com.coudevi.application.dto.ProductoRequestDto;
import com.coudevi.application.dto.ProductoResponseDto;

import java.util.List;

public interface IProductoService {
    ProductoResponseDto crear(ProductoRequestDto productoRequestDto);
    List<ProductoResponseDto> listar();
    List<ProductoResponseDto> listarPorCategoria(Long idCategoria);
}
