package org.bancocuscatlanproyecto.intraestructura.validation;

import org.bancocuscatlanproyecto.domain.model.Producto;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IProductoServicio;
import org.bancocuscatlanproyecto.domain.port.IUsuarioServicio;
import org.springframework.stereotype.Component;
@Component
public class ProductValidator {


    private final IProductoServicio productoServicio;

    public ProductValidator(IProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    }


    public void validarProducto(Producto producto) {
        productoServicio.findByCodigolOptional(producto.getCodigo())
                    .ifPresent(u -> {
                        throw new RuntimeException("El codigo del producto ya está registrado");
                    });

            if (producto.getCodigo() == null || producto.getCodigo().isBlank()) {
                throw new RuntimeException("El email es obligatorio");
            }


            if (producto.getIdCategoria() == null ) {
                throw new RuntimeException("El producto tiene que estar asociado a una categoria");
            }
        if ( producto.getDescripcion().isBlank()) {
            throw new RuntimeException("El producto tiene que contener una descripcion");
        }

    }
}
