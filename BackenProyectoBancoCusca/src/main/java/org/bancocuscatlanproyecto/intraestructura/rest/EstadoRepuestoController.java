package org.bancocuscatlanproyecto.intraestructura.rest;

import org.bancocuscatlanproyecto.aplication.EstadoRepuestoServicio;
import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//http://localhost:8085
@RequestMapping("/api/v1/admin/estadorepuesto")
public class EstadoRepuestoController {

    private final EstadoRepuestoServicio estadoRepuestoServicio;

    public EstadoRepuestoController(EstadoRepuestoServicio estadoRepuestoServicio) {
        this.estadoRepuestoServicio = estadoRepuestoServicio;
    }

    @PostMapping
    public ResponseEntity<EstadoRepuesto> save(@RequestBody EstadoRepuesto estadoRepuesto) {
        return  new ResponseEntity<>(estadoRepuestoServicio.save(estadoRepuesto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Iterable<EstadoRepuesto>> findAll() {
        return ResponseEntity.ok(estadoRepuestoServicio.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<EstadoRepuesto> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(estadoRepuestoServicio.findById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<HttpStatus> delete(@PathVariable Integer id) {
         estadoRepuestoServicio.deleteById(id);
         return ResponseEntity.ok().build();

    }




}
