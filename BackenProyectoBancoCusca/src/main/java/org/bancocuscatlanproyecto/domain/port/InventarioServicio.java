package org.bancocuscatlanproyecto.domain.port;

import org.bancocuscatlanproyecto.domain.model.Inventario;

import java.math.BigDecimal;

public interface InventarioServicio {

    Inventario findByProductoId(Integer productoId);

    void descontarStock(Integer productoId, BigDecimal cantidad);

    void aumentarStock(Integer productoId, BigDecimal cantidad);

    Inventario save(Inventario inventario);

    BigDecimal getStockActual(Integer productId);
}
