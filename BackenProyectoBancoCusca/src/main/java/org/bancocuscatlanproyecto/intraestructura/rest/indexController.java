package org.bancocuscatlanproyecto.intraestructura.rest;

import org.bancocuscatlanproyecto.aplication.ProductoServicio;
import org.bancocuscatlanproyecto.domain.model.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/home/")
public class indexController {

    private final ProductoServicio productoService;

    public indexController(ProductoServicio productoService) {
        this.productoService = productoService;
    }
    @GetMapping
    public ResponseEntity<Iterable<Producto>> findAll() {
        return ResponseEntity.ok(productoService.findAll());
    }
}
