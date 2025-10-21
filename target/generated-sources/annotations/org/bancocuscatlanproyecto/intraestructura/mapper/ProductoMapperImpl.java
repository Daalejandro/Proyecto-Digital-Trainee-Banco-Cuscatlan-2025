package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import javax.annotation.processing.Generated;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import org.bancocuscatlanproyecto.domain.model.Producto;
import org.bancocuscatlanproyecto.intraestructura.entities.Auditoria;
import org.bancocuscatlanproyecto.intraestructura.entities.CategoriaEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.EstadoRepuestoEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.ProductoEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T00:03:11-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class ProductoMapperImpl implements ProductoMapper {

    private final DatatypeFactory datatypeFactory;

    public ProductoMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public Producto toProducto(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }

        Producto producto = new Producto();

        producto.setId( productoEntity.getId() );
        producto.setNombre( productoEntity.getNombre() );
        producto.setCodigo( productoEntity.getCodigo() );
        producto.setDescripcion( productoEntity.getDescripcion() );
        producto.setImagenurl( productoEntity.getImagenurl() );
        producto.setPrecio( productoEntity.getPrecio() );
        producto.setUserId( productoEntityUsuarioEntityId( productoEntity ) );
        producto.setIdCategoria( productoEntityCategoriaEntityId( productoEntity ) );
        producto.setNombreCategoria( productoEntityCategoriaEntityNombre( productoEntity ) );
        producto.setIdEstadoRepuesto( productoEntityEstadoRepuestoEntityId( productoEntity ) );
        producto.setFechaCreacion( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( productoEntityAuditoriaFechaCreacion( productoEntity ) ) ) );
        producto.setFechaModificacion( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( productoEntityAuditoriaFechaModificacion( productoEntity ) ) ) );

        return producto;
    }

    @Override
    public Iterable<Producto> toProductoList(Iterable<ProductoEntity> productoEntities) {
        if ( productoEntities == null ) {
            return null;
        }

        ArrayList<Producto> iterable = new ArrayList<Producto>();
        for ( ProductoEntity productoEntity : productoEntities ) {
            iterable.add( toProducto( productoEntity ) );
        }

        return iterable;
    }

    @Override
    public ProductoEntity toProductoEntity(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        ProductoEntity productoEntity = new ProductoEntity();

        productoEntity.setUsuarioEntity( productoToUsuarioEntity( producto ) );
        productoEntity.setCategoriaEntity( productoToCategoriaEntity( producto ) );
        productoEntity.setEstadoRepuestoEntity( productoToEstadoRepuestoEntity( producto ) );
        productoEntity.setAuditoria( productoToAuditoria( producto ) );
        productoEntity.setId( producto.getId() );
        productoEntity.setNombre( producto.getNombre() );
        productoEntity.setCodigo( producto.getCodigo() );
        productoEntity.setDescripcion( producto.getDescripcion() );
        productoEntity.setImagenurl( producto.getImagenurl() );
        productoEntity.setPrecio( producto.getPrecio() );

        return productoEntity;
    }

    private XMLGregorianCalendar localDateToXmlGregorianCalendar( LocalDate localDate ) {
        if ( localDate == null ) {
            return null;
        }

        return datatypeFactory.newXMLGregorianCalendarDate(
            localDate.getYear(),
            localDate.getMonthValue(),
            localDate.getDayOfMonth(),
            DatatypeConstants.FIELD_UNDEFINED );
    }

    private XMLGregorianCalendar localDateTimeToXmlGregorianCalendar( LocalDateTime localDateTime ) {
        if ( localDateTime == null ) {
            return null;
        }

        return datatypeFactory.newXMLGregorianCalendar(
            localDateTime.getYear(),
            localDateTime.getMonthValue(),
            localDateTime.getDayOfMonth(),
            localDateTime.getHour(),
            localDateTime.getMinute(),
            localDateTime.getSecond(),
            localDateTime.get( ChronoField.MILLI_OF_SECOND ),
            DatatypeConstants.FIELD_UNDEFINED );
    }

    private static LocalDate xmlGregorianCalendarToLocalDate( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        return LocalDate.of( xcal.getYear(), xcal.getMonth(), xcal.getDay() );
    }

    private static LocalDateTime xmlGregorianCalendarToLocalDateTime( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        if ( xcal.getYear() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMonth() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getDay() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getHour() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMinute() != DatatypeConstants.FIELD_UNDEFINED
        ) {
            if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED
                && xcal.getMillisecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond(),
                    Duration.ofMillis( xcal.getMillisecond() ).getNano()
                );
            }
            else if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond()
                );
            }
            else {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute()
                );
            }
        }
        return null;
    }

    private Integer productoEntityUsuarioEntityId(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }
        UsuarioEntity usuarioEntity = productoEntity.getUsuarioEntity();
        if ( usuarioEntity == null ) {
            return null;
        }
        Integer id = usuarioEntity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Integer productoEntityCategoriaEntityId(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }
        CategoriaEntity categoriaEntity = productoEntity.getCategoriaEntity();
        if ( categoriaEntity == null ) {
            return null;
        }
        Integer id = categoriaEntity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String productoEntityCategoriaEntityNombre(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }
        CategoriaEntity categoriaEntity = productoEntity.getCategoriaEntity();
        if ( categoriaEntity == null ) {
            return null;
        }
        String nombre = categoriaEntity.getNombre();
        if ( nombre == null ) {
            return null;
        }
        return nombre;
    }

    private Integer productoEntityEstadoRepuestoEntityId(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }
        EstadoRepuestoEntity estadoRepuestoEntity = productoEntity.getEstadoRepuestoEntity();
        if ( estadoRepuestoEntity == null ) {
            return null;
        }
        Integer id = estadoRepuestoEntity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private LocalDateTime productoEntityAuditoriaFechaCreacion(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }
        Auditoria auditoria = productoEntity.getAuditoria();
        if ( auditoria == null ) {
            return null;
        }
        LocalDateTime fechaCreacion = auditoria.getFechaCreacion();
        if ( fechaCreacion == null ) {
            return null;
        }
        return fechaCreacion;
    }

    private LocalDateTime productoEntityAuditoriaFechaModificacion(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }
        Auditoria auditoria = productoEntity.getAuditoria();
        if ( auditoria == null ) {
            return null;
        }
        LocalDateTime fechaModificacion = auditoria.getFechaModificacion();
        if ( fechaModificacion == null ) {
            return null;
        }
        return fechaModificacion;
    }

    protected UsuarioEntity productoToUsuarioEntity(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        UsuarioEntity usuarioEntity = new UsuarioEntity();

        usuarioEntity.setId( producto.getUserId() );

        return usuarioEntity;
    }

    protected CategoriaEntity productoToCategoriaEntity(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        CategoriaEntity categoriaEntity = new CategoriaEntity();

        categoriaEntity.setId( producto.getIdCategoria() );
        categoriaEntity.setNombre( producto.getNombreCategoria() );

        return categoriaEntity;
    }

    protected EstadoRepuestoEntity productoToEstadoRepuestoEntity(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        EstadoRepuestoEntity estadoRepuestoEntity = new EstadoRepuestoEntity();

        estadoRepuestoEntity.setId( producto.getIdEstadoRepuesto() );

        return estadoRepuestoEntity;
    }

    protected Auditoria productoToAuditoria(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        Auditoria auditoria = new Auditoria();

        auditoria.setFechaCreacion( xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( producto.getFechaCreacion() ) ) );
        auditoria.setFechaModificacion( xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( producto.getFechaModificacion() ) ) );

        return auditoria;
    }
}
