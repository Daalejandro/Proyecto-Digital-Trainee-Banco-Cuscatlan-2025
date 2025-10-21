package org.bancocuscatlanproyecto.domain.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bancocuscatlanproyecto.intraestructura.entities.ProductoEntity;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Inventario {
    private Integer id;
    private BigDecimal stockActual;
    private Integer productoId;
    private String nombreProducto;

}
