package org.bancocuscatlanproyecto.domain.port;

import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;

public interface IEstadoRepuestoServicio {

    EstadoRepuesto save(EstadoRepuesto estado);
    EstadoRepuesto findById(Integer id);
    Iterable<EstadoRepuesto> findAll();
    void deleteById(Integer id);


}
