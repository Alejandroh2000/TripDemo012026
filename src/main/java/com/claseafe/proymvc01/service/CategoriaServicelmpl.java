package com.claseafe.proymvc01.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import com.claseafe.proymvc01.model.Categoria;

@Service
public class CategoriaServicelmpl implements ICategoriaService {

    private List<Categoria> lista;

    public CategoriaServicelmpl() {
        lista = new ArrayList<Categoria>();
        Categoria categoria1 = new Categoria();
        categoria1.setId(1);
        categoria1.setNombre("En la montaña");
        categoria1.setDescription("Trips para los amantes de la montaña");
        lista.add(categoria1);

        Categoria categoria2 = new Categoria();
        categoria2.setId(2);
        categoria2.setNombre("En la ciudad");
        categoria2.setDescription("Trips para los amantes de la ciudad");
        lista.add(categoria2);

        Categoria categoria3 = new Categoria();
        categoria3.setId(3);
        categoria3.setNombre("En los pueblos");
        categoria3.setDescription("Trips para los amantes de los pueblos");
        lista.add(categoria3);

        lista.add(categoria1);
        lista.add(categoria2);  
        lista.add(categoria3);

    }

    @Override
    public List<Categoria> buscarTodas() {
        return lista;
    }

    @Override
    public Categoria buscarPorId(Integer idCategoria) {
        for (Categoria categoria : lista) {
            if (categoria.getId().equals(idCategoria)) {
                return categoria;
            }
        }
        return null;
    }

    @Override
    public void guardar(Categoria categoria) {
        lista.add(categoria);
    }

    @Override
public void eliminar(Integer id) {
    lista.removeIf(c -> c.getId().equals(id));
}

    
}
