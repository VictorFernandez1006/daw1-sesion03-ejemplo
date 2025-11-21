package com.coudevi.domain.repository;

import com.coudevi.domain.model.Categoria;

import java.util.List;

public interface ICategoriaRepository {
    Categoria crear (Categoria categoria);
    List<Categoria> listar();
    Categoria findById(Long id);
    Categoria actualizar(Categoria categoria);
    void eliminar(Long id);
}
