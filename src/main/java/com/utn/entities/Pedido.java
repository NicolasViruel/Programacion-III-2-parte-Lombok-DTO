package com.utn.entities;

import com.utn.enums.Estado;
import com.utn.enums.FormaPago;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Pedido extends Base {

    private Usuario usuario;
    private LocalDate fecha;
    private Estado estado;
    private FormaPago formaPago;
    private List<DetallePedido> detalles;
}
