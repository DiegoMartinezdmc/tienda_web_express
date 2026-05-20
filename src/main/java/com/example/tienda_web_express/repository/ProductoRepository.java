package com.example.tienda_web_express.repository;

import com.example.tienda_web_express.model.Producto;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    @EntityGraph(attributePaths = "categoria")
    Optional<Producto> findById(Long id);

    @EntityGraph(attributePaths = "categoria")
    List<Producto> findByCategoriaIdOrderByNombreAsc(Long categoriaId);

    @EntityGraph(attributePaths = "categoria")
    List<Producto> findByNombreContainingIgnoreCaseOrderByNombreAsc(String nombre);

    @EntityGraph(attributePaths = "categoria")
    List<Producto> findAllByOrderByNombreAsc();

    @EntityGraph(attributePaths = "categoria")
    List<Producto> findByCategoriaIdAndNombreContainingIgnoreCaseOrderByNombreAsc(Long CategoriaId, String nombre);
}
