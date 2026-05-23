package com.example.tienda_web_express.model;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CarritoItem {

    private Long productoId;
    private String nombre;
    private BigDecimal precio;
    private int cantidad;

    public BigDecimal getSubtotal() {
        return precio.multiply(BigDecimal.valueOf(cantidad));
    }

    public void incrementarCantidad(int cantidad) {
        this.cantidad += cantidad;
    }
}
