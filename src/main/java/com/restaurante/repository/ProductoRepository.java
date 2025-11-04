package com.restaurante.repository;

import com.restaurante.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByActivoTrueOrderByNombreAsc();
    List<Producto> findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(Integer idCategoria);
}
