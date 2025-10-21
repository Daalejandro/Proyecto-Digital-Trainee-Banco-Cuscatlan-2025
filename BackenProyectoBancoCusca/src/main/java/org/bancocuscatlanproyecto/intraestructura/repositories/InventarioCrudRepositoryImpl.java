package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.domain.model.Inventario;
import org.bancocuscatlanproyecto.domain.port.InventarioServicio;
import org.bancocuscatlanproyecto.intraestructura.entities.InventarioEntity;
import org.bancocuscatlanproyecto.intraestructura.mapper.InventarioMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
    public class InventarioCrudRepositoryImpl implements InventarioServicio {

        private final InventarioRepositoryCrud inventarioRepo;
        private final InventarioMapper inventarioMapper;

        public InventarioCrudRepositoryImpl(InventarioRepositoryCrud inventarioRepo, InventarioMapper inventarioMapper) {
            this.inventarioRepo = inventarioRepo;
            this.inventarioMapper = inventarioMapper;
        }

        @Override
        public Inventario findByProductoId(Integer productoId) {

            InventarioEntity entity = inventarioRepo.findByProductoEntityId(productoId)
                    .orElseThrow(() -> new RuntimeException("Inventario no encontrado para producto: " + productoId));
            return inventarioMapper.toInventario(entity);
        }

        @Override
        public void descontarStock(Integer productoId, BigDecimal cantidad) {
            InventarioEntity inv = inventarioRepo.findByProductoEntityId(productoId)
                    .orElseThrow(() -> new RuntimeException("Inventario no encontrado para producto: " + productoId));

            if (inv.getStockActual().compareTo(cantidad) < 0) {
                throw new RuntimeException("Stock insuficiente para producto ID: " + productoId);
            }

            inv.setStockActual(inv.getStockActual().subtract(cantidad));
            inventarioRepo.save(inv);
        }

        @Override
        public void aumentarStock(Integer productoId, BigDecimal cantidad) {
            InventarioEntity inv = inventarioRepo.findByProductoEntityId(productoId)
                    .orElseThrow(() -> new RuntimeException("Inventario no encontrado para producto: " + productoId));

            inv.setStockActual(inv.getStockActual().add(cantidad));
            inventarioRepo.save(inv);
        }

        @Override
        public Inventario save(Inventario inventario) {
            InventarioEntity entity = inventarioMapper.toInventarioEntity(inventario);
            return inventarioMapper.toInventario(inventarioRepo.save(entity));
        }

    @Override
    public BigDecimal getStockActual(Integer productId) {
        InventarioEntity inv = inventarioRepo.findByProductoEntityId(productId)
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado para el producto: " + productId));

        return inv.getStockActual();
    }
}

