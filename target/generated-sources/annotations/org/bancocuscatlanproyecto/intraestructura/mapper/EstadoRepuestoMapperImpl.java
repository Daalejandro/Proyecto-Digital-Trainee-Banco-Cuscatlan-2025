package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.annotation.processing.Generated;
import org.bancocuscatlanproyecto.domain.model.EstadoRepuesto;
import org.bancocuscatlanproyecto.intraestructura.entities.Auditoria;
import org.bancocuscatlanproyecto.intraestructura.entities.EstadoRepuestoEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T00:03:11-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class EstadoRepuestoMapperImpl implements EstadoRepuestoMapper {

    @Override
    public EstadoRepuesto toEstadoRepuesto(EstadoRepuestoEntity estadoRepuesto) {
        if ( estadoRepuesto == null ) {
            return null;
        }

        EstadoRepuesto estadoRepuesto1 = new EstadoRepuesto();

        estadoRepuesto1.setId( estadoRepuesto.getId() );
        estadoRepuesto1.setNombre( estadoRepuesto.getNombre() );
        estadoRepuesto1.setFechaCreacion( estadoRepuestoAuditoriaFechaCreacion( estadoRepuesto ) );
        estadoRepuesto1.setFechaModificacion( estadoRepuestoAuditoriaFechaModificacion( estadoRepuesto ) );

        return estadoRepuesto1;
    }

    @Override
    public Iterable<EstadoRepuesto> toEstadoRepuestoList(Iterable<EstadoRepuestoEntity> estadoRepuestos) {
        if ( estadoRepuestos == null ) {
            return null;
        }

        ArrayList<EstadoRepuesto> iterable = new ArrayList<EstadoRepuesto>();
        for ( EstadoRepuestoEntity estadoRepuestoEntity : estadoRepuestos ) {
            iterable.add( toEstadoRepuesto( estadoRepuestoEntity ) );
        }

        return iterable;
    }

    @Override
    public EstadoRepuestoEntity toEstadoRepuestoEntity(EstadoRepuesto estadoRepuesto) {
        if ( estadoRepuesto == null ) {
            return null;
        }

        EstadoRepuestoEntity estadoRepuestoEntity = new EstadoRepuestoEntity();

        estadoRepuestoEntity.setAuditoria( estadoRepuestoToAuditoria( estadoRepuesto ) );
        estadoRepuestoEntity.setId( estadoRepuesto.getId() );
        estadoRepuestoEntity.setNombre( estadoRepuesto.getNombre() );

        return estadoRepuestoEntity;
    }

    private LocalDateTime estadoRepuestoAuditoriaFechaCreacion(EstadoRepuestoEntity estadoRepuestoEntity) {
        if ( estadoRepuestoEntity == null ) {
            return null;
        }
        Auditoria auditoria = estadoRepuestoEntity.getAuditoria();
        if ( auditoria == null ) {
            return null;
        }
        LocalDateTime fechaCreacion = auditoria.getFechaCreacion();
        if ( fechaCreacion == null ) {
            return null;
        }
        return fechaCreacion;
    }

    private LocalDateTime estadoRepuestoAuditoriaFechaModificacion(EstadoRepuestoEntity estadoRepuestoEntity) {
        if ( estadoRepuestoEntity == null ) {
            return null;
        }
        Auditoria auditoria = estadoRepuestoEntity.getAuditoria();
        if ( auditoria == null ) {
            return null;
        }
        LocalDateTime fechaModificacion = auditoria.getFechaModificacion();
        if ( fechaModificacion == null ) {
            return null;
        }
        return fechaModificacion;
    }

    protected Auditoria estadoRepuestoToAuditoria(EstadoRepuesto estadoRepuesto) {
        if ( estadoRepuesto == null ) {
            return null;
        }

        Auditoria auditoria = new Auditoria();

        auditoria.setFechaCreacion( estadoRepuesto.getFechaCreacion() );
        auditoria.setFechaModificacion( estadoRepuesto.getFechaModificacion() );

        return auditoria;
    }
}
