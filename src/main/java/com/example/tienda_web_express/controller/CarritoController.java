package com.example.tienda_web_express.controller;

import com.example.tienda_web_express.model.CarritoItem;
import com.example.tienda_web_express.model.Producto;
import com.example.tienda_web_express.service.ProductoService;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class CarritoController {

    private static final String CARRITO_SESSION_KEY = "carrito";

    private final ProductoService productoService;

    @GetMapping("/carrito")
    public String verCarrito(HttpSession session, Model model) {
        List<CarritoItem> carrito = obtenerCarrito(session);
        model.addAttribute("carrito", carrito);
        model.addAttribute("total", calcularTotal(carrito));
        return "carrito/index";
    }

    @PostMapping("/carrito/agregar/{productoId}")
    public String agregarProducto(@PathVariable Long productoId,
                                  @RequestParam(defaultValue = "1") int cantidad,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        Producto producto = productoService.findById(productoId);
        int cantidadSegura = Math.max(1, cantidad);

        if (!producto.estaDisponible()) {
            redirectAttributes.addFlashAttribute("error", "El producto no tiene stock disponible.");
            return "redirect:/productos";
        }

        List<CarritoItem> carrito = obtenerCarrito(session);
        CarritoItem itemExistente = buscarItem(carrito, productoId);

        if (itemExistente != null) {
            int nuevaCantidad = Math.min(itemExistente.getCantidad() + cantidadSegura, producto.getStock());
            itemExistente.setCantidad(nuevaCantidad);
        } else {
            int cantidadInicial = Math.min(cantidadSegura, producto.getStock());
            carrito.add(new CarritoItem(producto.getId(), producto.getNombre(), producto.getPrecio(), cantidadInicial));
        }

        session.setAttribute(CARRITO_SESSION_KEY, carrito);
        redirectAttributes.addFlashAttribute("success", "Producto agregado al carrito.");
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/eliminar/{productoId}")
    public String eliminarProducto(@PathVariable Long productoId,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {
        List<CarritoItem> carrito = obtenerCarrito(session);
        carrito.removeIf(item -> item.getProductoId().equals(productoId));
        session.setAttribute(CARRITO_SESSION_KEY, carrito);
        redirectAttributes.addFlashAttribute("success", "Producto eliminado del carrito.");
        return "redirect:/carrito";
    }

    @PostMapping("/carrito/finalizar")
    public String finalizarPedido(HttpSession session, RedirectAttributes redirectAttributes) {
        List<CarritoItem> carrito = obtenerCarrito(session);
        if (carrito.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Agrega productos antes de finalizar el pedido.");
            return "redirect:/carrito";
        }

        session.removeAttribute(CARRITO_SESSION_KEY);
        redirectAttributes.addFlashAttribute("success", "Pedido confirmado. Gracias por tu compra.");
        return "redirect:/carrito";
    }

    @SuppressWarnings("unchecked")
    private List<CarritoItem> obtenerCarrito(HttpSession session) {
        Object carrito = session.getAttribute(CARRITO_SESSION_KEY);
        if (carrito instanceof List<?>) {
            return (List<CarritoItem>) carrito;
        }
        List<CarritoItem> nuevoCarrito = new ArrayList<>();
        session.setAttribute(CARRITO_SESSION_KEY, nuevoCarrito);
        return nuevoCarrito;
    }

    private CarritoItem buscarItem(List<CarritoItem> carrito, Long productoId) {
        return carrito.stream()
                .filter(item -> item.getProductoId().equals(productoId))
                .findFirst()
                .orElse(null);
    }

    private BigDecimal calcularTotal(List<CarritoItem> carrito) {
        return carrito.stream()
                .map(CarritoItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
