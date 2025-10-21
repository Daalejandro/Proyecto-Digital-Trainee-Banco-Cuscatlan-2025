package org.bancocuscatlanproyecto.aplication;
import org.bancocuscatlanproyecto.domain.model.Inventario;
import org.bancocuscatlanproyecto.domain.port.InventarioServicio;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class InventarioServicioo {

    private final InventarioServicio inventarioService;

    public InventarioServicioo(InventarioServicio inventarioService) {
        this.inventarioService = inventarioService;
    }

    public Inventario obtenerInventario(Integer productoId) {
        return inventarioService.findByProductoId(productoId);
    }

    public void aumentarStock(Integer productoId, BigDecimal cantidad) {
        inventarioService.aumentarStock(productoId, cantidad);
    }

    public void descontarStock(Integer productoId, BigDecimal cantidad) {
        inventarioService.descontarStock(productoId, cantidad);
    }
}
