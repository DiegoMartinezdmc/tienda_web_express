package com.example.tienda_web_express.controller;

import com.example.tienda_web_express.model.CarritoItem;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class CarritoModelAdvice {

    private static final String CARRITO_SESSION_KEY = "carrito";

    @ModelAttribute("cantidadCarrito")
    public int cantidadCarrito(HttpSession session) {
        Object carrito = session.getAttribute(CARRITO_SESSION_KEY);
        if (!(carrito instanceof List<?> items)) {
            return 0;
        }
        return items.stream()
                .filter(CarritoItem.class::isInstance)
                .map(CarritoItem.class::cast)
                .mapToInt(CarritoItem::getCantidad)
                .sum();
    }
}
