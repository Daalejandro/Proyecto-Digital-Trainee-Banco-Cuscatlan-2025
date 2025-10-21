package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import org.bancocuscatlanproyecto.domain.model.Orden;
import org.bancocuscatlanproyecto.domain.model.OrdenProducto;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenProductoEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T00:03:11-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class OrdenMapperImpl implements OrdenMapper {

    @Autowired
    private OrdenProductoMapper ordenProductoMapper;
    private final DatatypeFactory datatypeFactory;

    public OrdenMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public Orden toOrden(OrdenEntity ordenEntity) {
        if ( ordenEntity == null ) {
            return null;
        }

        Orden orden = new Orden();

        orden.setId( ordenEntity.getId() );
        orden.setFechaOrdeCreada( xmlGregorianCalendarToLocalDate( localDateTimeToXmlGregorianCalendar( ordenEntity.getFechaOrdeCreada() ) ) );
        orden.setOrdenesProductos( ordenProductoEntityListToOrdenProductoList( ordenEntity.getOrdenProductos() ) );
        orden.setEstadoOrden( ordenEntity.getEstadoOrden() );
        orden.setIdUsuario( ordenEntityUsuarioEntityId( ordenEntity ) );

        return orden;
    }

    @Override
    public Iterable<Orden> toOrdenList(Iterable<OrdenEntity> ordenEntities) {
        if ( ordenEntities == null ) {
            return null;
        }

        ArrayList<Orden> iterable = new ArrayList<Orden>();
        for ( OrdenEntity ordenEntity : ordenEntities ) {
            iterable.add( toOrden( ordenEntity ) );
        }

        return iterable;
    }

    @Override
    public OrdenEntity toOrdenEntity(Orden Orden) {
        if ( Orden == null ) {
            return null;
        }

        OrdenEntity ordenEntity = new OrdenEntity();

        ordenEntity.setUsuarioEntity( ordenToUsuarioEntity( Orden ) );
        ordenEntity.setId( Orden.getId() );
        ordenEntity.setFechaOrdeCreada( xmlGregorianCalendarToLocalDateTime( localDateToXmlGregorianCalendar( Orden.getFechaOrdeCreada() ) ) );
        ordenEntity.setOrdenProductos( ordenProductoListToOrdenProductoEntityList( Orden.getOrdenesProductos() ) );
        ordenEntity.setEstadoOrden( Orden.getEstadoOrden() );

        return ordenEntity;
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

    protected List<OrdenProducto> ordenProductoEntityListToOrdenProductoList(List<OrdenProductoEntity> list) {
        if ( list == null ) {
            return null;
        }

        List<OrdenProducto> list1 = new ArrayList<OrdenProducto>( list.size() );
        for ( OrdenProductoEntity ordenProductoEntity : list ) {
            list1.add( ordenProductoMapper.toOrdenProducto( ordenProductoEntity ) );
        }

        return list1;
    }

    private Integer ordenEntityUsuarioEntityId(OrdenEntity ordenEntity) {
        if ( ordenEntity == null ) {
            return null;
        }
        UsuarioEntity usuarioEntity = ordenEntity.getUsuarioEntity();
        if ( usuarioEntity == null ) {
            return null;
        }
        Integer id = usuarioEntity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected UsuarioEntity ordenToUsuarioEntity(Orden orden) {
        if ( orden == null ) {
            return null;
        }

        UsuarioEntity usuarioEntity = new UsuarioEntity();

        usuarioEntity.setId( orden.getIdUsuario() );

        return usuarioEntity;
    }

    protected List<OrdenProductoEntity> ordenProductoListToOrdenProductoEntityList(List<OrdenProducto> list) {
        if ( list == null ) {
            return null;
        }

        List<OrdenProductoEntity> list1 = new ArrayList<OrdenProductoEntity>( list.size() );
        for ( OrdenProducto ordenProducto : list ) {
            list1.add( ordenProductoMapper.toOrdenProductoEntity( ordenProducto ) );
        }

        return list1;
    }
}
