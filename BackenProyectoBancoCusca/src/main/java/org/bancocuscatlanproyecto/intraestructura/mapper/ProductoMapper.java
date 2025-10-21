package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.intraestructura.entities.ProductoEntity;
import org.bancocuscatlanproyecto.domain.model.Producto;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "nombre", target = "nombre"),
            @Mapping(source = "codigo", target = "codigo"),
            @Mapping(source = "descripcion", target = "descripcion"),
            @Mapping(source = "imagenurl", target = "imagenurl"),
            @Mapping(source = "precio", target = "precio"),
            @Mapping(source = "usuarioEntity.id", target = "userId"),
            @Mapping(source = "categoriaEntity.id", target = "idCategoria"),
            @Mapping(source = "categoriaEntity.nombre", target = "nombreCategoria"),
            @Mapping(source = "estadoRepuestoEntity.id", target = "idEstadoRepuesto"),
            @Mapping(source = "auditoria.fechaCreacion", target = "fechaCreacion"),
            @Mapping(source = "auditoria.fechaModificacion", target = "fechaModificacion")

    })


    Producto toProducto(ProductoEntity productoEntity);
    Iterable<Producto> toProductoList(Iterable<ProductoEntity> productoEntities);

    @InheritInverseConfiguration
    ProductoEntity toProductoEntity(Producto producto);

}
