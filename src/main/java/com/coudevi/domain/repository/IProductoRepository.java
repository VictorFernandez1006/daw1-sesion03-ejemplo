package com.coudevi.domain.repository;

import com.coudevi.domain.model.Producto;

import java.util.List;

public interface IProductoRepository {
    Producto crear (Producto producto);
    List<Producto> listar();
    List<Producto> listarPorCategoria(Long idCategoria);
}
