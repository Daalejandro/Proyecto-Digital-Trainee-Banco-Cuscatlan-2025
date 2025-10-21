package org.bancocuscatlanproyecto.intraestructura.rest;

import org.bancocuscatlanproyecto.aplication.InventarioServicioo;
import org.bancocuscatlanproyecto.domain.model.Inventario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/inventario")
@CrossOrigin
public class InventarioController {

    private final InventarioServicioo inventarioServicio;

    public InventarioController(InventarioServicioo inventarioServicio) {
        this.inventarioServicio = inventarioServicio;
    }

    @GetMapping("/{productoId}")
    public ResponseEntity<Inventario> getInventario(@PathVariable Integer productoId) {
        return ResponseEntity.ok(inventarioServicio.obtenerInventario(productoId));
    }

    @PostMapping
    public ResponseEntity<String> agregarStock(@RequestParam Integer productoId,
                                               @RequestParam BigDecimal cantidad) {
        inventarioServicio.aumentarStock(productoId, cantidad);
        return ResponseEntity.ok("Stock agregado correctamente");
    }
}
