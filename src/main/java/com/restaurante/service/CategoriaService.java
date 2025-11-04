package com.restaurante.service;

import com.restaurante.domain.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    List<Categoria> getCategorias(boolean soloActivas);
    Optional<Categoria> getCategoria(Integer idCategoria);
}
