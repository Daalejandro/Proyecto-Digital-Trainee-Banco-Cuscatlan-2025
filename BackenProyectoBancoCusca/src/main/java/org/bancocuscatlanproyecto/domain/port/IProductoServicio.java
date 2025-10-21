package org.bancocuscatlanproyecto.domain.port;

import org.bancocuscatlanproyecto.domain.model.Producto;
import org.bancocuscatlanproyecto.domain.model.Usuario;

import java.util.Optional;

public interface IProductoServicio {
    Producto save(Producto producto);
    Iterable<Producto> findAll();
    Producto findById(Integer id);
    void deleteById(Integer id);

    Producto finfByCodigo(String codigo);
    Optional<Producto> findByCodigolOptional(String codigo);
}
