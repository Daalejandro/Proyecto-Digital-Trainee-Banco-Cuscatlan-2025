package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.intraestructura.entities.InventarioEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface InventarioRepositoryCrud extends CrudRepository<InventarioEntity, Integer> {

    Optional<InventarioEntity> findByProductoEntityId(Integer productoId);
}
