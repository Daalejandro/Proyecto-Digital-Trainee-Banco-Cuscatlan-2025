package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.intraestructura.entities.EstadoRepuestoEntity;
import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface EstadoRepuestoMapper {
    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "nombre", target = "nombre"),
                    @Mapping(source = "auditoria.fechaCreacion", target = "fechaCreacion"),
                    @Mapping(source = "auditoria.fechaModificacion", target = "fechaModificacion")
            }
    )
    EstadoRepuesto toEstadoRepuesto(EstadoRepuestoEntity estadoRepuesto);
    Iterable<EstadoRepuesto> toEstadoRepuestoList(Iterable<EstadoRepuestoEntity> estadoRepuestos);

    @InheritInverseConfiguration
    EstadoRepuestoEntity toEstadoRepuestoEntity(EstadoRepuesto estadoRepuesto);


}
