package org.bancocuscatlanproyecto.domain.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrdenProducto {
    private Integer id;
    private BigDecimal cantidad;
    private BigDecimal precio;
    private Integer productId;

    public BigDecimal getTotalItem() {
        return precio.multiply(cantidad);
    }


}
