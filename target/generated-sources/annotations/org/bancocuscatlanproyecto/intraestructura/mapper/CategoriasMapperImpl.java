package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.annotation.processing.Generated;
import org.bancocuscatlanproyecto.domain.model.Categoria;
import org.bancocuscatlanproyecto.intraestructura.entities.Auditoria;
import org.bancocuscatlanproyecto.intraestructura.entities.CategoriaEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T00:03:11-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class CategoriasMapperImpl implements CategoriasMapper {

    @Override
    public Categoria toCategoria(CategoriaEntity categoriaEntity) {
        if ( categoriaEntity == null ) {
            return null;
        }

        Categoria categoria = new Categoria();

        categoria.setId( categoriaEntity.getId() );
        categoria.setNombre( categoriaEntity.getNombre() );
        categoria.setFechaCreacion( categoriaEntityAuditoriaFechaCreacion( categoriaEntity ) );
        categoria.setFechaModificacion( categoriaEntityAuditoriaFechaModificacion( categoriaEntity ) );

        return categoria;
    }

    @Override
    public Iterable<Categoria> toCategoriaList(Iterable<CategoriaEntity> categoriaEntities) {
        if ( categoriaEntities == null ) {
            return null;
        }

        ArrayList<Categoria> iterable = new ArrayList<Categoria>();
        for ( CategoriaEntity categoriaEntity : categoriaEntities ) {
            iterable.add( toCategoria( categoriaEntity ) );
        }

        return iterable;
    }

    @Override
    public CategoriaEntity toCategoriaEntity(Categoria categoria) {
        if ( categoria == null ) {
            return null;
        }

        CategoriaEntity categoriaEntity = new CategoriaEntity();

        categoriaEntity.setAuditoria( categoriaToAuditoria( categoria ) );
        categoriaEntity.setId( categoria.getId() );
        categoriaEntity.setNombre( categoria.getNombre() );

        return categoriaEntity;
    }

    private LocalDateTime categoriaEntityAuditoriaFechaCreacion(CategoriaEntity categoriaEntity) {
        if ( categoriaEntity == null ) {
            return null;
        }
        Auditoria auditoria = categoriaEntity.getAuditoria();
        if ( auditoria == null ) {
            return null;
        }
        LocalDateTime fechaCreacion = auditoria.getFechaCreacion();
        if ( fechaCreacion == null ) {
            return null;
        }
        return fechaCreacion;
    }

    private LocalDateTime categoriaEntityAuditoriaFechaModificacion(CategoriaEntity categoriaEntity) {
        if ( categoriaEntity == null ) {
            return null;
        }
        Auditoria auditoria = categoriaEntity.getAuditoria();
        if ( auditoria == null ) {
            return null;
        }
        LocalDateTime fechaModificacion = auditoria.getFechaModificacion();
        if ( fechaModificacion == null ) {
            return null;
        }
        return fechaModificacion;
    }

    protected Auditoria categoriaToAuditoria(Categoria categoria) {
        if ( categoria == null ) {
            return null;
        }

        Auditoria auditoria = new Auditoria();

        auditoria.setFechaCreacion( categoria.getFechaCreacion() );
        auditoria.setFechaModificacion( categoria.getFechaModificacion() );

        return auditoria;
    }
}
