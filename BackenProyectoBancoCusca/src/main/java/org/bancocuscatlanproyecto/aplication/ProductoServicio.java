package org.bancocuscatlanproyecto.aplication;

import org.bancocuscatlanproyecto.domain.model.Inventario;
import org.bancocuscatlanproyecto.domain.model.Producto;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IProductoServicio;
import org.bancocuscatlanproyecto.domain.port.InventarioServicio;
import org.bancocuscatlanproyecto.intraestructura.validation.ProductValidator;

import java.math.BigDecimal;

public class ProductoServicio {

    private final IProductoServicio productService;
    private final ProductValidator productValidator;
    private final InventarioServicio inventarioServicio;

    public ProductoServicio(IProductoServicio productService, ProductValidator productValidator, InventarioServicio inventarioServicio) {
        this.productService = productService;
        this.productValidator = productValidator;
        this.inventarioServicio = inventarioServicio;
    }


    public Producto save(Producto product) {
        productValidator.validarProducto(product);

        Producto productoGuardado = productService.save(product);

        //Crear inventario automáticamente con stock cero al guardar un producto
        Inventario inventario = new Inventario();
        inventario.setProductoId(productoGuardado.getId());
        inventario.setStockActual(BigDecimal.ZERO);
        inventarioServicio.save(inventario);

        return productoGuardado; //
    }

    public Producto findByCodigo(String codigo) {
        return productService.finfByCodigo(codigo);
    }

    public Iterable<Producto> findAll() {
        return productService.findAll();
    }

    public Producto findById(Integer id) {
        return productService.findById(id);
    }

    public void deleteByid(Integer id) {
        productService.deleteById(id);
    }
}
