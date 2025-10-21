package org.bancocuscatlanproyecto.domain.port;

import org.bancocuscatlanproyecto.domain.model.Usuario;

import java.util.Optional;

public interface IUsuarioServicio {
    Usuario save(Usuario usuario);
    Usuario findByEmail(String email);
    Usuario findById(Integer id);
    Iterable<Usuario> findAll();

    Optional<Usuario> findByEmailOptional(String email);

}
