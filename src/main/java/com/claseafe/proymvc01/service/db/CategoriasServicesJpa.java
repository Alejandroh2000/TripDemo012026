package com.claseafe.proymvc01.service.db;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.repository.ICategoriaRepository;
import com.claseafe.proymvc01.service.ICategoriaService;

@Primary
@Service

public class CategoriasServicesJpa implements ICategoriaService {


    @Autowired
    private ICategoriaRepository categoriaService;

    @Override
    public List<Categoria> buscarTodas() {
        return categoriaService.findAll();
    }


    @Override
    public Categoria buscarPorId(Integer idCategoria) {
        Optional<Categoria> optional
    = categoriaService.findById(idCategoria);
        if (optional.isPresent()) {
            return optional.get();
        }
        else {
            return null;
        }
    }

    @Override
    public void guardar(Categoria categoria) {
        categoriaService.save(categoria);
    }


    @Override
    public void eliminar(Integer id) {
       categoriaService.deleteById(id);
    }


}
