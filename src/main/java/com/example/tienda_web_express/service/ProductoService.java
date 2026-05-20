package com.example.tienda_web_express.service;

import com.example.tienda_web_express.model.Producto;
import com.example.tienda_web_express.repository.ProductoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    @Transactional(readOnly = true)
    public List<Producto> findAll() {
        return productoRepository.findAllByOrderByNombreAsc();
    }

    @Transactional(readOnly = true)
    public List<Producto> findForCatalog(Long categoriaId, String query) {
       boolean hasCategoria = categoriaId != null;
       boolean hasQuery = query != null && !query.isBlank();
       if (hasCategoria && hasQuery) {
           return productoRepository.findByCategoriaIdAndNombreContainingIgnoreCaseOrderByNombreAsc(categoriaId, query.trim());
       }
       if (hasCategoria) {
           return productoRepository.findByCategoriaIdOrderByNombreAsc(categoriaId);
       }
       if (hasQuery) {
           return productoRepository.findByNombreContainingIgnoreCaseOrderByNombreAsc(query.trim());
       }
       return findAll();
    }

    @Transactional(readOnly = true)
    public Producto findById(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
    }
}
