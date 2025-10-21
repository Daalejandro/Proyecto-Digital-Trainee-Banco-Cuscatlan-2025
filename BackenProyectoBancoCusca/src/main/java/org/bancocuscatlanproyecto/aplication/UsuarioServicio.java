package org.bancocuscatlanproyecto.aplication;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IUsuarioServicio;
import org.bancocuscatlanproyecto.intraestructura.validation.UsuarioValidator;

public class UsuarioServicio {
    private final IUsuarioServicio userService;
    private final UsuarioValidator usuariovalidator;

    public UsuarioServicio(IUsuarioServicio userService, UsuarioValidator usuario) {
        this.userService = userService;
        this.usuariovalidator = usuario;
    } //llamamos el @BeanConfiguration

    public Usuario savee(Usuario usuario) {
        usuariovalidator.validarUsuario(usuario);

        return userService.save(usuario);
    }
    public Usuario findByEmail(String email) {
        return userService.findByEmail(email);
    }

    public Usuario findById(Integer id) {
        return userService.findById(id);
    }

    public Iterable<Usuario> findAll() {
        return userService.findAll();
    }

}
