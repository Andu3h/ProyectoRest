package com.restaurante.service;

import com.restaurante.domain.Producto;
import com.restaurante.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> getProductos(boolean soloActivos) {
        return soloActivos ? repo.findByActivoTrueOrderByNombreAsc()
                           : repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> getProductosPorCategoria(Integer idCategoria) {
        return repo.findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(idCategoria);
    }
}
