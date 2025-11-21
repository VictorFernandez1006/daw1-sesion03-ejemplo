package com.coudevi.application.service;

import com.coudevi.application.dto.CategoriaRequestDto;
import com.coudevi.application.dto.CategoriaResponseDto;

import java.util.List;

public interface ICategoriaService {
    CategoriaResponseDto crear(CategoriaRequestDto categoriaRequestDto);
    List<CategoriaResponseDto> listar ();
    CategoriaResponseDto actualizar(Long id, CategoriaRequestDto categoriaRequestDto);
    void eliminar(Long id);
}
