package org.bancocuscatlanproyecto.aplication;

import org.bancocuscatlanproyecto.domain.model.Categoria;
import org.bancocuscatlanproyecto.domain.port.ICategoriaServicio;


public class CategoriaServicio {

    private final ICategoriaServicio categoriaService;

    public CategoriaServicio(ICategoriaServicio categoriaService) {
        this.categoriaService = categoriaService;
    }


    public Categoria save(Categoria categoria) {
        if (categoria.getId() != null) {
            Categoria existente = categoriaService.findById(categoria.getId());
            categoria.setFechaCreacion(existente.getFechaCreacion());
        }
        return categoriaService.save(categoria);
    }


    public Iterable<Categoria> findAll() {
        return categoriaService.findAll();
    }

    public Categoria findById(Integer id) {
        return categoriaService.findById(id);
    }

    public void deleteByid(Integer id) {
        categoriaService.deleteById(id);
    }
}
