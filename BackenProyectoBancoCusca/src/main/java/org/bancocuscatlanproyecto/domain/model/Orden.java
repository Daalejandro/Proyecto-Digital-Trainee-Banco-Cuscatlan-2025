package org.bancocuscatlanproyecto.domain.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class Orden {

    private Integer id;
    private LocalDate fechaOrdeCreada;
    private List<OrdenProducto> ordenesProductos;
    private EstadoOrden estadoOrden;
    private Integer idUsuario;

    public Orden() {
        ordenesProductos = new ArrayList<OrdenProducto>();
    }

    public BigDecimal getTotalPrecioOrdenn() { //“ Metodo que calcula y devuelve el total de la orden sumando todos los productos.”
        return this.ordenesProductos.stream().map(ordenProducto -> ordenProducto.getTotalItem()).reduce(
                BigDecimal.ZERO, BigDecimal::add
        );
    }




}
