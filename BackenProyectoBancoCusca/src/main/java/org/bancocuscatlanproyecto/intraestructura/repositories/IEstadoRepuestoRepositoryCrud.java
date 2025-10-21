package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.intraestructura.entities.EstadoRepuestoEntity;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;

public interface IEstadoRepuestoRepositoryCrud extends CrudRepository<EstadoRepuestoEntity, Integer> {


}
