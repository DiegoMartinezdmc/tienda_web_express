package com.example.tienda_web_express.controller;

import com.example.tienda_web_express.service.ProductoService;
import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequiredArgsConstructor
public class PedidoController {

    private final ProductoService productoService;

    @GetMapping("/pedido/nuevo/{id}")
    public String formulario(@PathVariable Long id,
                             @RequestParam(defaultValue = "1") int cantidad,
                             Model model) {
        model.addAttribute("producto", productoService.findById(id));
        model.addAttribute("cantidad", cantidad);
        return "pedido/formulario";
    }

    @PostMapping("/pedido")
    public String confirmar(@RequestParam String nombre,
                            @RequestParam String email,
                            @RequestParam Long productoId,
                            @RequestParam int cantidad,
                            @RequestParam(defaultValue = "") String comentario,
                            Model model) {
        model.addAttribute("nombre", nombre);
        model.addAttribute("email", email);
        model.addAttribute("producto", productoService.findById(productoId));
        model.addAttribute("cantidad", cantidad);
        model.addAttribute("comentario", comentario);
        return "pedido/confirmacion";
    }

    @PostMapping(value = "/pedido", params = "ajax")
    @ResponseBody
    public Map<String, Object> confirmarAjax(@RequestParam String nombre,
                                              @RequestParam String email,
                                              @RequestParam Long productoId,
                                              @RequestParam int cantidad,
                                              @RequestParam(defaultValue = "") String comentario) {
        var producto = productoService.findById(productoId);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("nombre", nombre);
        result.put("email", email);
        result.put("producto", producto.getNombre());
        result.put("productoId", producto.getId());
        result.put("cantidad", cantidad);
        result.put("comentario", comentario);
        return result;
    }
}
