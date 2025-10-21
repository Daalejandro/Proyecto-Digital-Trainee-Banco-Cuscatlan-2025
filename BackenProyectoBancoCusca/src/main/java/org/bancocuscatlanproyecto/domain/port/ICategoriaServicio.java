package org.bancocuscatlanproyecto.domain.port;

import org.bancocuscatlanproyecto.domain.model.Categoria;

public interface ICategoriaServicio {

    Categoria save(Categoria categoria);
    Iterable<Categoria> findAll();
    Categoria findById(Integer id);
    void deleteById(Integer id);



}
