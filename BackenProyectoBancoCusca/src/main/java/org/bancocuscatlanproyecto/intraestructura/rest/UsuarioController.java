package org.bancocuscatlanproyecto.intraestructura.rest;

import org.bancocuscatlanproyecto.aplication.UsuarioServicio;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.springframework.web.bind.annotation.*;

@RestController
//http://localhost:8085
@RequestMapping("/api/v1/users")
//http://localhost:8085/api/v1/users

public class UsuarioController {

 private final UsuarioServicio usuarioServicio;

    public UsuarioController(UsuarioServicio userService) {
        this.usuarioServicio = userService;
    }

    @PostMapping
    public Usuario save(@RequestBody Usuario usuario) {   //Convertir de json a user
        return usuarioServicio.savee(usuario);
    }

    @GetMapping
    public Iterable<Usuario> getAllUsers() {
        return usuarioServicio.findAll();
    }

    @GetMapping("/{id}")
    public Usuario findById(@PathVariable Integer id) {  //Convertir la variable pasada al tipo de dato correspondiente
        return usuarioServicio.findById(id);
    }

}
