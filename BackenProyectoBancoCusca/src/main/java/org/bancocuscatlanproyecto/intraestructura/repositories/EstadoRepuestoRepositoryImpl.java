package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.domain.port.IEstadoRepuestoServicio;
import org.bancocuscatlanproyecto.intraestructura.mapper.EstadoRepuestoMapper;
import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;
import org.springframework.stereotype.Repository;

@Repository
public class EstadoRepuestoRepositoryImpl implements IEstadoRepuestoServicio {

    private final IEstadoRepuestoRepositoryCrud estadoRepuestoRepositoryCrud;
    private final EstadoRepuestoMapper estadoRepuestoMapper;

    public EstadoRepuestoRepositoryImpl(IEstadoRepuestoRepositoryCrud estadoRepuestoRepositoryCrud, EstadoRepuestoMapper estadoRepuestoMapper) {
        this.estadoRepuestoRepositoryCrud = estadoRepuestoRepositoryCrud;
        this.estadoRepuestoMapper = estadoRepuestoMapper;
    }


    @Override
    public EstadoRepuesto save(EstadoRepuesto estadoRepuesto) {
        return estadoRepuestoMapper.toEstadoRepuesto(estadoRepuestoRepositoryCrud.save
                (estadoRepuestoMapper.toEstadoRepuestoEntity(estadoRepuesto)));
    }

    @Override
    public EstadoRepuesto findById(Integer id) {
        return  estadoRepuestoMapper.toEstadoRepuesto(estadoRepuestoRepositoryCrud.findById(id).orElseThrow(

                () -> new RuntimeException("Estado Repuesto no encontrado")
        ));
    }

    @Override
    public Iterable<EstadoRepuesto> findAll() {
        return estadoRepuestoMapper.toEstadoRepuestoList(estadoRepuestoRepositoryCrud.findAll());
    }

    @Override
    public void deleteById(Integer id) {
            estadoRepuestoRepositoryCrud.findById(id).orElseThrow(
                    () -> new RuntimeException("Estado Repuesto con id:" + id +" no encontrado")
            );
            estadoRepuestoRepositoryCrud.deleteById(id);
    }
}
