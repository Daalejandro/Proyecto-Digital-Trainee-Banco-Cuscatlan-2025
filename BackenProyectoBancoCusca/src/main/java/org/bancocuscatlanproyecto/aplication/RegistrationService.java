package org.bancocuscatlanproyecto.aplication;

import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IUsuarioServicio;
import org.bancocuscatlanproyecto.intraestructura.validation.UsuarioValidator;

public class RegistrationService {
    private final IUsuarioServicio usuarioService;
    private final UsuarioValidator usuarioValidator;

    // Para registrar un usuario
    public RegistrationService(IUsuarioServicio usuarioService,UsuarioValidator usuarioValidator) {
        this.usuarioService = usuarioService;
        this.usuarioValidator = usuarioValidator;
    }

    public Usuario registrarUsuario(Usuario usuario) {
        usuarioValidator.validarUsuario(usuario);
        return usuarioService.save(usuario);
    }

}
