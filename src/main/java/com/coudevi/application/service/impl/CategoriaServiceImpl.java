package com.coudevi.application.service.impl;

import com.coudevi.application.dto.CategoriaRequestDto;
import com.coudevi.application.dto.CategoriaResponseDto;
import com.coudevi.application.mapper.ICategoriaMapper;
import com.coudevi.application.service.ICategoriaService;
import com.coudevi.domain.model.Categoria;
import com.coudevi.domain.repository.ICategoriaRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CategoriaServiceImpl implements ICategoriaService {
    private final ICategoriaRepository categoryRepository;
    private final ICategoriaMapper categoriaMapper;
    private final EntityManager entityManager;

    public CategoriaServiceImpl(ICategoriaRepository categoryRepository, ICategoriaMapper categoriaMapper, EntityManager entityManager) {
        this.categoryRepository = categoryRepository;
        this.categoriaMapper = categoriaMapper;
        this.entityManager = entityManager;
    }

    @Override
    public CategoriaResponseDto crear(CategoriaRequestDto categoriaRequestDto) {
        try {
            entityManager.getTransaction().begin();

            Categoria categoria = categoriaMapper.toEntity(categoriaRequestDto);
            Categoria categoriaSaved = categoryRepository.crear(categoria);

            entityManager.getTransaction().commit();
            return categoriaMapper.toDto(categoriaSaved);

        } catch (RuntimeException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw e;
        }
    }

    @Override
    public List<CategoriaResponseDto> listar() {
        return categoryRepository.listar()
                .stream()
                .map(categoriaMapper::toDto)
                .toList();
    }
}
