package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IUsuarioRepositoryCrud extends CrudRepository<UsuarioEntity, Integer> {
    Optional<UsuarioEntity> findByEmail(String email);

}
