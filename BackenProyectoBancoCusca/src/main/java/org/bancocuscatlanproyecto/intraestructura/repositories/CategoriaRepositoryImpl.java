package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.domain.port.ICategoriaServicio;
import org.bancocuscatlanproyecto.intraestructura.mapper.CategoriasMapper;
import org.bancocuscatlanproyecto.domain.model.Categoria;
import org.springframework.stereotype.Repository;

@Repository
public class CategoriaRepositoryImpl implements ICategoriaServicio {
    private final ICategoriaRepositoryCrud categoriaRepositoryCrud;
    private final CategoriasMapper categoriasMapper;

    public CategoriaRepositoryImpl(ICategoriaRepositoryCrud categoriaRepositoryCrud, CategoriasMapper categoriasMapper) {
        this.categoriaRepositoryCrud = categoriaRepositoryCrud;
        this.categoriasMapper = categoriasMapper;
    }


    @Override
    public Categoria save(Categoria categorias) {

        return categoriasMapper.toCategoria(categoriaRepositoryCrud.save(categoriasMapper.toCategoriaEntity(categorias)));
    }

    @Override
    public Iterable<Categoria> findAll() {
        return categoriasMapper.toCategoriaList(categoriaRepositoryCrud.findAll());
    }

    @Override
    public Categoria findById(Integer id) {
        return categoriasMapper.toCategoria(categoriaRepositoryCrud.findById(id).orElseThrow(

                () -> new RuntimeException("Categoria con id" + id + " no encontrada")
        ));
    }

    @Override
    public void deleteById(Integer id) {
        categoriaRepositoryCrud.findById(id).orElseThrow(
                () -> new RuntimeException("Categoria con id" + id + " no encontrada")
        );
        categoriaRepositoryCrud.deleteById(id);

    }
}
