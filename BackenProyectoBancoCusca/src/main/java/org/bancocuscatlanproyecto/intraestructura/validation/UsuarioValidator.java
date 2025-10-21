package org.bancocuscatlanproyecto.intraestructura.validation;

import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IUsuarioServicio;
import org.springframework.stereotype.Component;

@Component
public class UsuarioValidator {

    private final IUsuarioServicio usuarioService;

    public UsuarioValidator(IUsuarioServicio usuarioService) {
        this.usuarioService = usuarioService;
    }

    public void validarUsuario(Usuario usuario) {
        usuarioService.findByEmailOptional(usuario.getEmail())
                .ifPresent(u -> {
                    throw new RuntimeException("El correo ya está registrado en la base de datos");
                });

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new RuntimeException("El email es obligatorio");
        }

        if (!usuario.getEmail().contains("@")) {
            throw new RuntimeException("El email no es válido");
        }

        if (usuario.getContrasenia() == null || usuario.getContrasenia().isBlank()) {
            throw new RuntimeException("La contraseña es obligatoria");
        }

        if (usuario.getContrasenia().length() < 6) {
            throw new RuntimeException("La contraseña debe tener mínimo 6 caracteres");
        }
    }
}