package com.coudevi.domain.repository.impl;

import com.coudevi.domain.model.Producto;
import com.coudevi.domain.repository.IProductoRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ProductoRepositoryImpl implements IProductoRepository {
    private final EntityManager entityManager;

    public ProductoRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Producto crear(Producto producto) {
        entityManager.persist(producto);
        return producto;
    }

    @Override
    public List<Producto> listar() {
        return entityManager.createQuery("SELECT p FROM Producto p", Producto.class)
                .getResultList();
    }

    @Override
    public List<Producto> listarPorCategoria(Long idCategoria) {
        String jpql = "SELECT p FROM Producto p WHERE p.categoria.id = :id";
        return entityManager.createQuery(jpql, Producto.class)
                .setParameter("id", idCategoria)
                .getResultList();
    }
}
