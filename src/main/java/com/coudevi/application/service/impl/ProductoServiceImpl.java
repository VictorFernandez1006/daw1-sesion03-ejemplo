package com.coudevi.application.service.impl;

import com.coudevi.application.dto.ProductoRequestDto;
import com.coudevi.application.dto.ProductoResponseDto;
import com.coudevi.application.mapper.ICategoriaMapper;
import com.coudevi.application.mapper.IProductoMapper;
import com.coudevi.application.service.IProductoService;
import com.coudevi.domain.model.Categoria;
import com.coudevi.domain.model.Producto;
import com.coudevi.domain.repository.ICategoriaRepository;
import com.coudevi.domain.repository.IProductoRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ProductoServiceImpl implements IProductoService {
    private final IProductoRepository productoRepository;
    private final IProductoMapper productoMapper;
    private final ICategoriaRepository categoriaRepository;
    private final EntityManager entityManager;

    public ProductoServiceImpl(IProductoRepository productoRepository, IProductoMapper productoMapper, ICategoriaRepository categoriaRepository, EntityManager entityManager) {
        this.productoRepository = productoRepository;
        this.productoMapper = productoMapper;
        this.categoriaRepository = categoriaRepository;
        this.entityManager = entityManager;
    }

    @Override
    public ProductoResponseDto crear(ProductoRequestDto productoRequestDto) {
        try {
            entityManager.getTransaction().begin();

            Categoria categoria = categoriaRepository.findById(productoRequestDto.idCategoria());
            if (categoria == null) {
                throw new IllegalArgumentException(
                        "La categoría con id " + productoRequestDto.idCategoria() + " no existe");
            }

            Producto producto = productoMapper.toEntity(productoRequestDto, categoria);
            Producto productoSaved = productoRepository.crear(producto);

            entityManager.getTransaction().commit();
            return productoMapper.toDto(productoSaved);

        } catch (RuntimeException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw e;
        }
    }

    @Override
    public List<ProductoResponseDto> listar() {
        return productoRepository.listar().stream()
                .map(productoMapper::toDto)
                .toList();
    }

    @Override
    public List<ProductoResponseDto> listarPorCategoria(Long idCategoria) {
        return productoRepository.listarPorCategoria(idCategoria).stream()
                .map(productoMapper::toDto)
                .toList();
    }
}
