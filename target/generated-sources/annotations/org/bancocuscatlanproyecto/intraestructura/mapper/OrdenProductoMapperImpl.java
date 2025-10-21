package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.util.ArrayList;
import javax.annotation.processing.Generated;
import org.bancocuscatlanproyecto.domain.model.OrdenProducto;
import org.bancocuscatlanproyecto.intraestructura.entities.OrdenProductoEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.ProductoEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T00:03:11-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class OrdenProductoMapperImpl implements OrdenProductoMapper {

    @Override
    public OrdenProducto toOrdenProducto(OrdenProductoEntity ordenProductoEntity) {
        if ( ordenProductoEntity == null ) {
            return null;
        }

        OrdenProducto ordenProducto = new OrdenProducto();

        ordenProducto.setId( ordenProductoEntity.getId() );
        ordenProducto.setCantidad( ordenProductoEntity.getCantidad() );
        ordenProducto.setPrecio( ordenProductoEntity.getPrecio() );
        ordenProducto.setProductId( ordenProductoEntityProductIdId( ordenProductoEntity ) );

        return ordenProducto;
    }

    @Override
    public Iterable<OrdenProducto> toOrdenProductoList(Iterable<OrdenProductoEntity> ordenProductoEntities) {
        if ( ordenProductoEntities == null ) {
            return null;
        }

        ArrayList<OrdenProducto> iterable = new ArrayList<OrdenProducto>();
        for ( OrdenProductoEntity ordenProductoEntity : ordenProductoEntities ) {
            iterable.add( toOrdenProducto( ordenProductoEntity ) );
        }

        return iterable;
    }

    @Override
    public OrdenProductoEntity toOrdenProductoEntity(OrdenProducto ordenProducto) {
        if ( ordenProducto == null ) {
            return null;
        }

        OrdenProductoEntity ordenProductoEntity = new OrdenProductoEntity();

        ordenProductoEntity.setProductId( ordenProductoToProductoEntity( ordenProducto ) );
        ordenProductoEntity.setId( ordenProducto.getId() );
        ordenProductoEntity.setCantidad( ordenProducto.getCantidad() );
        ordenProductoEntity.setPrecio( ordenProducto.getPrecio() );

        return ordenProductoEntity;
    }

    private Integer ordenProductoEntityProductIdId(OrdenProductoEntity ordenProductoEntity) {
        if ( ordenProductoEntity == null ) {
            return null;
        }
        ProductoEntity productId = ordenProductoEntity.getProductId();
        if ( productId == null ) {
            return null;
        }
        Integer id = productId.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected ProductoEntity ordenProductoToProductoEntity(OrdenProducto ordenProducto) {
        if ( ordenProducto == null ) {
            return null;
        }

        ProductoEntity productoEntity = new ProductoEntity();

        productoEntity.setId( ordenProducto.getProductId() );

        return productoEntity;
    }
}
