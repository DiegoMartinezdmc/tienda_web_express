package com.example.tienda_web_express.controller;

import com.example.tienda_web_express.service.CategoriaService;
import com.example.tienda_web_express.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    @GetMapping("/productos")
    public String catalog(
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) String q,
            Model model) {
        model.addAttribute("productos", productoService.findForCatalog(categoriaId, q));
        model.addAttribute("categorias", categoriaService.findAll());
        model.addAttribute("categoriaId", categoriaId);
        model.addAttribute("q", q);
        return "productos/catalogo";
    }

    @GetMapping("/productos/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.findById(id));
        return "productos/detalle";
    }
}
