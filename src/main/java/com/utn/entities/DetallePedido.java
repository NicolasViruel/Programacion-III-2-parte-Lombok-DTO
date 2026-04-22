package com.utn.entities;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString(callSuper = true, exclude = "pedido")
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DetallePedido extends Base implements Calculable {

    private Pedido pedido;
    private Producto producto;
    private int cantidad;
    private double precioUnitario;

    @Override
    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }
}
