package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.domain.model.Orden;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring",uses = {OrdenProductoMapper.class}) //Usamos el uses para el mapeo de obj OrdenProductoEntity
public interface OrdenMapper {
    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "fechaOrdeCreada", target = "fechaOrdeCreada"),
                    @Mapping(source = "ordenProductos", target = "ordenesProductos"),
                    @Mapping(source = "estadoOrden", target = "estadoOrden"),
                    @Mapping(source = "usuarioEntity.id", target = "idUsuario")
            }
    )
    Orden toOrden(OrdenEntity ordenEntity);
    Iterable<Orden> toOrdenList(Iterable<OrdenEntity> ordenEntities);

    @InheritInverseConfiguration
    OrdenEntity toOrdenEntity(Orden Orden);

}
