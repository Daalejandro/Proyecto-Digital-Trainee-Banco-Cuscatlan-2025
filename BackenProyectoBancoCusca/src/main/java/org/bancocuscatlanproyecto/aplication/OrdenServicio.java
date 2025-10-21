package org.bancocuscatlanproyecto.aplication;

import org.bancocuscatlanproyecto.domain.model.EstadoOrden;
import org.bancocuscatlanproyecto.domain.model.Orden;
import org.bancocuscatlanproyecto.domain.port.IOrdenServicio;
import org.bancocuscatlanproyecto.domain.port.InventarioServicio;
import org.springframework.transaction.annotation.Transactional;

public class OrdenServicio {

    private final IOrdenServicio iOrdenServicio;
    private final InventarioServicio iInventarioServicio;

    public OrdenServicio(IOrdenServicio ordenServicio, InventarioServicio iInventarioServicio) {
        this.iOrdenServicio = ordenServicio;
        this.iInventarioServicio = iInventarioServicio;
    }


    @Transactional
    public Orden save(Orden orden) {

        boolean esConfirmada = orden.getEstadoOrden().equals(EstadoOrden.CONFIRMADO);

        // VALIDAR ANTES DE GUARDAR
        if (esConfirmada) {
            for (var det : orden.getOrdenesProductos()) {
                var stock = iInventarioServicio.getStockActual(det.getProductId());
                if (stock.compareTo(det.getCantidad()) < 0) {
                    // SE CORTA EL FLUJO → NO GUARDA NADA
                    throw new RuntimeException("Stock insuficiente para el producto ID: " + det.getProductId());
                }
            }
        }

       //Ahora guaradmos la orden
        Orden saved = this.iOrdenServicio.save(orden);

        //Descontamos los productos
        if (esConfirmada) {
            saved.getOrdenesProductos().forEach(det ->
                    iInventarioServicio.descontarStock(det.getProductId(), det.getCantidad())
            );
        }

        return saved;
    }


    public Iterable<Orden> findAll() {
        return this.iOrdenServicio.findAll();
    }

    public Iterable<Orden> findByUserId(Integer id) {
        return this.iOrdenServicio.findByUserId(id);
    }

    public Orden findById(Integer id) {
        return this.iOrdenServicio.findByID(id);
    }

    public void updateOrdenById(Integer id, String state) {

        Orden ordenDB = this.iOrdenServicio.findByID(id);
        EstadoOrden nuevoEstado = EstadoOrden.valueOf(state);

        // ✅ CONFIRMADA → CANCELADA --> devolver stock
        if (ordenDB.getEstadoOrden().equals(EstadoOrden.CONFIRMADO)
                && nuevoEstado.equals(EstadoOrden.CANCELADO)) {
            ordenDB.getOrdenesProductos().forEach(det ->
                    iInventarioServicio.aumentarStock(det.getProductId(), det.getCantidad())
            );
        }

        // ✅ CANCELADA → CONFIRMADA --> volver a descontar stock
        if (ordenDB.getEstadoOrden().equals(EstadoOrden.CANCELADO)
                && nuevoEstado.equals(EstadoOrden.CONFIRMADO)) {

            ordenDB.getOrdenesProductos().forEach(det -> {
                var stock = iInventarioServicio.getStockActual(det.getProductId());
                if (stock.compareTo(det.getCantidad()) < 0) {
                    throw new RuntimeException("Stock insuficiente para confirmar la orden");
                }
                iInventarioServicio.descontarStock(det.getProductId(), det.getCantidad());
            });
        }

        this.iOrdenServicio.updateOrdenById(id, state);
    }
}




