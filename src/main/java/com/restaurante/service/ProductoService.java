package com.restaurante.service;

import com.restaurante.domain.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> getProductos(boolean soloActivos);
    List<Producto> getProductosPorCategoria(Integer idCategoria);
}
