package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IProductoServicio;
import org.bancocuscatlanproyecto.intraestructura.mapper.ProductoMapper;
import org.bancocuscatlanproyecto.domain.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProductoRepositorioImpl implements IProductoServicio {

    private final IProductoCrudRepository productoCrudRepository;
    private final ProductoMapper productoMapper;

    public ProductoRepositorioImpl(IProductoCrudRepository productoCrudRepository, ProductoMapper productoMapper) {
        this.productoCrudRepository = productoCrudRepository;
        this.productoMapper = productoMapper;
    }


    @Override
    public Producto save(Producto repuesto) {

        return productoMapper.toProducto(productoCrudRepository.save(productoMapper.toProductoEntity(repuesto)));
    }

    @Override
    public Iterable<Producto> findAll() {
        return productoMapper.toProductoList(productoCrudRepository.findAll());
    }

    @Override
    public Producto findById(Integer id) {
        return productoMapper.toProducto(productoCrudRepository.findById(id).orElseThrow(

                () -> new RuntimeException("Categoria con id" + id + " no encontrado")
        ));
    }

    @Override
    public void deleteById(Integer id) {
        productoCrudRepository.findById(id).orElseThrow(
                () -> new RuntimeException(" Prodcuto con Id : " +" no encontrado")
        );
        productoCrudRepository.deleteById(id);

    }

    @Override
    public Producto finfByCodigo(String codigo) {
        return productoMapper.toProducto(productoCrudRepository.findByCodigo(codigo).orElseThrow(
                () -> new RuntimeException("Producto no encontrado")
        ));
    }

    @Override
    public Optional<Producto> findByCodigolOptional(String codigo) {
        return productoCrudRepository.findByCodigo(codigo).map(productoMapper::toProducto);
    }
}
