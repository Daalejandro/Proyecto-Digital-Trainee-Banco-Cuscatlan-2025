package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;
import org.bancocuscatlanproyecto.domain.model.Inventario;
import org.bancocuscatlanproyecto.intraestructura.entities.EstadoRepuestoEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.InventarioEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring",uses = {ProductoMapper.class})
public interface InventarioMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "stockActual", target = "stockActual"),
            @Mapping(source = "productoEntity.id", target = "productoId")
    })
    Inventario toInventario(InventarioEntity inventarioEntity);

    Iterable<Inventario> toInventarioList(Iterable<InventarioEntity> inventarioEntities);

    @InheritInverseConfiguration
    InventarioEntity toInventarioEntity(Inventario inventario);
}