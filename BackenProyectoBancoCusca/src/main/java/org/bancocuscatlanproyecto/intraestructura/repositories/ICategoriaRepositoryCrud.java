package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.intraestructura.entities.CategoriaEntity;
import org.springframework.data.repository.CrudRepository;

public interface ICategoriaRepositoryCrud extends CrudRepository<CategoriaEntity,Integer> {
}
