package org.bancocuscatlanproyecto.intraestructura.repositories;

import jakarta.transaction.Transactional;
import org.bancocuscatlanproyecto.domain.model.EstadoOrden;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface IOrdenCrudRepository extends CrudRepository<OrdenEntity, Integer> {

    @Transactional
    @Modifying
    @Query("update OrdenEntity o set o.estadoOrden=:estadoOrden where o.id =:id") //Actualiza el estado de la orden
    void updateOrdenById(Integer id, EstadoOrden estadoOrden);

    Iterable<OrdenEntity> findByUsuarioEntity(UsuarioEntity usuarioEntity);//Obtenemos todas las ordnes por un id de usuario
}
