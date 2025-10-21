package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.domain.model.EstadoOrden;
import org.bancocuscatlanproyecto.domain.model.Orden;
import org.bancocuscatlanproyecto.domain.port.IOrdenServicio;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.bancocuscatlanproyecto.intraestructura.mapper.OrdenMapper;
import org.springframework.stereotype.Repository;

@Repository
public class OrdenCrudRepositoryImpl implements IOrdenServicio {
    private final IOrdenCrudRepository ordenCrudRepository;
    private final OrdenMapper ordenMapper;

    public OrdenCrudRepositoryImpl(IOrdenCrudRepository ordenCrudRepository, OrdenMapper ordenMapper) {
        this.ordenCrudRepository = ordenCrudRepository;
        this.ordenMapper = ordenMapper;
    }


    @Override
    public Orden save(Orden orden) {

        OrdenEntity ordenEntity = ordenMapper.toOrdenEntity(orden);

        //Se le asigna a cada detalle de la lista a que orden pertenece
        ordenEntity.getOrdenProductos().forEach(
                ordenProductoEntity -> ordenProductoEntity.setOrdenEntity(ordenEntity)
        );
        return ordenMapper.toOrden(ordenCrudRepository.save(ordenEntity));
    }

    @Override
    public Orden findByID(Integer id) {
        return ordenMapper.toOrden(ordenCrudRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Orden con id: "+ id + " no encontrada")
        ));
    }

    @Override
    public Iterable<Orden> findAll() {
        return  ordenMapper.toOrdenList(ordenCrudRepository.findAll());
    }

    @Override
    public Iterable<Orden> findByUserId(Integer userId) {
        UsuarioEntity  usuarioEntity = new UsuarioEntity();
        usuarioEntity.setId(userId);

        return ordenMapper.toOrdenList(ordenCrudRepository.findByUsuarioEntity(usuarioEntity));
    }

    @Override
    public void updateOrdenById(Integer id, String estado) {
        if (estado.equals(EstadoOrden.CANCELADO)) {
            ordenCrudRepository.updateOrdenById(id, EstadoOrden.CANCELADO);
        }else{
            ordenCrudRepository.updateOrdenById(id, EstadoOrden.CONFIRMADO);
        }
    }
}
