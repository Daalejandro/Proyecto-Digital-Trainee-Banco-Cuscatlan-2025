package org.bancocuscatlanproyecto.intraestructura.rest;

import org.bancocuscatlanproyecto.aplication.CategoriaServicio;
import org.bancocuscatlanproyecto.domain.model.Categoria;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
//http://localhost:8085
@RequestMapping("/api/v1/admin/categorias")
public class CategoriaController {


    private final CategoriaServicio categoriaServicio;

    public CategoriaController(CategoriaServicio categoriaServicio) {
        this.categoriaServicio = categoriaServicio;
    }

    @PostMapping
    public ResponseEntity<Categoria>save(@RequestBody Categoria categoria) {   //Convertir de json a user
        return new ResponseEntity<>(categoriaServicio.save(categoria),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> findById(@PathVariable Integer id) {  //Convertir la variable
        return ResponseEntity.ok(categoriaServicio.findById(id));
    }
    @GetMapping
    public ResponseEntity<Iterable<Categoria>> findAll() {
        return ResponseEntity.ok(categoriaServicio.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus>deleteById(@PathVariable Integer id) {
        categoriaServicio.deleteByid(id);
        return ResponseEntity.ok().build();
    }
}
