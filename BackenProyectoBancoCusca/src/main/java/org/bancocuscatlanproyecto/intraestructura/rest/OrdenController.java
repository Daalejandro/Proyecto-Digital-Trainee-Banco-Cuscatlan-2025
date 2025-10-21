package org.bancocuscatlanproyecto.intraestructura.rest;

import lombok.extern.slf4j.Slf4j;
import org.bancocuscatlanproyecto.aplication.OrdenServicio;
import org.bancocuscatlanproyecto.domain.model.EstadoOrden;
import org.bancocuscatlanproyecto.domain.model.Orden;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ordenes")
@Slf4j
public class OrdenController {
    private final OrdenServicio ordenServicio;


    public OrdenController(OrdenServicio ordenServicio) {
        this.ordenServicio = ordenServicio;
    }

    @PostMapping
    public ResponseEntity<Orden> crearOrden(@RequestBody Orden orden) {
        if(orden.getEstadoOrden().toString().equals(EstadoOrden.CANCELADO.toString())) {
            orden.setEstadoOrden(EstadoOrden.CANCELADO);
        }else {
            orden.setEstadoOrden(EstadoOrden.CONFIRMADO);
        }
        return ResponseEntity.ok(ordenServicio.save(orden));
    }

    @PostMapping("/update/state/orden")
    public ResponseEntity updateStateById(@RequestParam Integer id, @RequestParam String estado) {
        ordenServicio.updateOrdenById(id, estado);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Iterable<Orden>> finAll() {
        return ResponseEntity.ok().body(ordenServicio.findAll());
    }

    @GetMapping("{variable}")
    public ResponseEntity<Orden> findById(@PathVariable("variable") Integer id) {
        return ResponseEntity.ok((ordenServicio.findById(id)));
    }

    @GetMapping("/by_user/{id}")
    public ResponseEntity<Iterable<Orden>> findByUserId(@PathVariable("id") Integer userId) {
        return ResponseEntity.ok(ordenServicio.findByUserId(userId));
    }

}
