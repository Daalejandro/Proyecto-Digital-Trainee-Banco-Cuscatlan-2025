package org.bancocuscatlanproyecto.aplication;

import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;
import org.bancocuscatlanproyecto.domain.port.IEstadoRepuestoServicio;

import java.util.ArrayList;
import java.util.List;

public class EstadoRepuestoServicio {

    private final IEstadoRepuestoServicio estadoRepuestoServicio;

    private List<EstadoRepuesto> estadoRepuestos;

    public EstadoRepuestoServicio(IEstadoRepuestoServicio estadoRepuestoServicio) {
        this.estadoRepuestoServicio = estadoRepuestoServicio;
        estadoRepuestos = new ArrayList<EstadoRepuesto>();
    }

    public EstadoRepuesto save(EstadoRepuesto estadoRepuesto) {
        if (estadoRepuesto.getId() != null) {
            EstadoRepuesto estado = estadoRepuestoServicio.findById(estadoRepuesto.getId());
            estadoRepuesto.setFechaCreacion(estado.getFechaCreacion());
            return estadoRepuestoServicio.save(estadoRepuesto);
        } else {
            return estadoRepuestoServicio.save(estadoRepuesto);
        }
    }

    public Iterable<EstadoRepuesto> findAll() {

        return estadoRepuestoServicio.findAll();
    }

    public EstadoRepuesto findById(Integer id) {
        return estadoRepuestoServicio.findById(id);
    }

    public void deleteById(Integer id) {
        estadoRepuestoServicio.deleteById(id);
    }


}
