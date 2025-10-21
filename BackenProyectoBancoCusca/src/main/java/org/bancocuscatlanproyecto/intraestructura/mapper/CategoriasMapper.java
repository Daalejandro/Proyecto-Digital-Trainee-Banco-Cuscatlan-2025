package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.intraestructura.entities.CategoriaEntity;
import org.bancocuscatlanproyecto.domain.model.Categoria;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CategoriasMapper {

    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "nombre", target = "nombre"),
                    @Mapping(source = "auditoria.fechaCreacion", target = "fechaCreacion"),
                    @Mapping(source = "auditoria.fechaModificacion", target = "fechaModificacion")
            }
    )
    Categoria toCategoria(CategoriaEntity categoriaEntity);
    Iterable<Categoria> toCategoriaList(Iterable<CategoriaEntity> categoriaEntities);

    @InheritInverseConfiguration
    CategoriaEntity toCategoriaEntity(Categoria categoria);

}
