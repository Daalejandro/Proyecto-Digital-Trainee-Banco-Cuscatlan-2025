package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.intraestructura.entities.ProductoEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IProductoCrudRepository extends CrudRepository<ProductoEntity, Integer> {
    Optional<ProductoEntity> findByCodigo(String codigo);
}
