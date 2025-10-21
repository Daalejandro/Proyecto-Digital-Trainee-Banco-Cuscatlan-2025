package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.util.ArrayList;
import javax.annotation.processing.Generated;
import org.bancocuscatlanproyecto.domain.model.Inventario;
import org.bancocuscatlanproyecto.intraestructura.entities.InventarioEntity;
import org.bancocuscatlanproyecto.intraestructura.entities.ProductoEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T01:31:48-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class InventarioMapperImpl implements InventarioMapper {

    @Override
    public Inventario toInventario(InventarioEntity inventarioEntity) {
        if ( inventarioEntity == null ) {
            return null;
        }

        Inventario inventario = new Inventario();

        inventario.setId( inventarioEntity.getId() );
        inventario.setStockActual( inventarioEntity.getStockActual() );
        inventario.setProductoId( inventarioEntityProductoEntityId( inventarioEntity ) );

        return inventario;
    }

    @Override
    public Iterable<Inventario> toInventarioList(Iterable<InventarioEntity> inventarioEntities) {
        if ( inventarioEntities == null ) {
            return null;
        }

        ArrayList<Inventario> iterable = new ArrayList<Inventario>();
        for ( InventarioEntity inventarioEntity : inventarioEntities ) {
            iterable.add( toInventario( inventarioEntity ) );
        }

        return iterable;
    }

    @Override
    public InventarioEntity toInventarioEntity(Inventario inventario) {
        if ( inventario == null ) {
            return null;
        }

        InventarioEntity inventarioEntity = new InventarioEntity();

        inventarioEntity.setProductoEntity( inventarioToProductoEntity( inventario ) );
        inventarioEntity.setId( inventario.getId() );
        inventarioEntity.setStockActual( inventario.getStockActual() );

        return inventarioEntity;
    }

    private Integer inventarioEntityProductoEntityId(InventarioEntity inventarioEntity) {
        if ( inventarioEntity == null ) {
            return null;
        }
        ProductoEntity productoEntity = inventarioEntity.getProductoEntity();
        if ( productoEntity == null ) {
            return null;
        }
        Integer id = productoEntity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected ProductoEntity inventarioToProductoEntity(Inventario inventario) {
        if ( inventario == null ) {
            return null;
        }

        ProductoEntity productoEntity = new ProductoEntity();

        productoEntity.setId( inventario.getProductoId() );

        return productoEntity;
    }
}
