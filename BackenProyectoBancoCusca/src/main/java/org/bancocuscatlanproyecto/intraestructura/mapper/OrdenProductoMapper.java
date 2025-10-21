package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.domain.model.OrdenProducto;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenProductoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring",uses = {ProductoMapper.class})
public interface OrdenProductoMapper {

    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "cantidad", target = "cantidad"),
                    @Mapping(source = "precio", target = "precio"),
                    @Mapping(source = "productId.id", target = "productId")
            }
    )
    OrdenProducto toOrdenProducto(OrdenProductoEntity ordenProductoEntity);
    Iterable<OrdenProducto> toOrdenProductoList(Iterable<OrdenProductoEntity> ordenProductoEntities);

    @InheritInverseConfiguration
    OrdenProductoEntity toOrdenProductoEntity(OrdenProducto ordenProducto);


}
