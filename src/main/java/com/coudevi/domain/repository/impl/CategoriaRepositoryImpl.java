package com.coudevi.domain.repository.impl;

import com.coudevi.domain.model.Categoria;
import com.coudevi.domain.repository.ICategoriaRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CategoriaRepositoryImpl implements ICategoriaRepository {
    private final EntityManager entityManager;

    public CategoriaRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Categoria crear(Categoria categoria) {
        entityManager.persist(categoria);
        return categoria;
    }

    @Override
    public List<Categoria> listar() {
        return entityManager.createQuery("SELECT c FROM Categoria c", Categoria.class)
                .getResultList();
    }

    @Override
    public Categoria findById(Long id) {
        return entityManager.find(Categoria.class, id);
    }

    @Override
    public Categoria actualizar(Categoria categoria) {
        return entityManager.merge(categoria);
    }

    @Override
    public void eliminar(Long id) {
        Categoria categoria = entityManager.find(Categoria.class, id);
        if (categoria != null) {
            entityManager.remove(categoria);
        }
    }
}
