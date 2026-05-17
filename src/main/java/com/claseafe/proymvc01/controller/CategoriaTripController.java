package com.claseafe.proymvc01.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.claseafe.proymvc01.model.Categoria;
import com.claseafe.proymvc01.service.ICategoriaService;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;


@Controller
@RequestMapping(value="/categorias") 
public class CategoriaTripController {

    @Autowired
    private ICategoriaService serviceCategoria;
   
    @GetMapping("/index")
    public String mostrarIndex(Model model) {
        List<Categoria> lista = serviceCategoria.buscarTodas();
        model.addAttribute("categorias", lista);
        return "categoriasTrip/listCategoria";
    }

    @GetMapping("/create")
    public String crear() {
    return "categoriasTrip/formCategoria";
    }



    @PostMapping("/save")

    public String guardar(Categoria categoria, BindingResult result, RedirectAttributes attributes) {
        if (result.hasErrors()) {
        for (ObjectError error: result.getAllErrors()) {
            System.out.println(error.getDefaultMessage());
        }
        return "categoriasTrip/formCategoria";
    }

        serviceCategoria.guardar(categoria);
        attributes.addFlashAttribute("msg", "La categoria fue guardada");
        return "redirect:/categorias/index";
        
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Integer id, Model model) {
    Categoria categoria = serviceCategoria.buscarPorId(id);
    model.addAttribute("categoria", categoria);
    return "categoriasTrip/formCategoria";
}

// Eliminar categoría
    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes attributes) {
    serviceCategoria.eliminar(id);
    attributes.addFlashAttribute("msg", "La categoría fue eliminada");
    return "redirect:/categorias/index";}


    /*public String guardar(@RequestParam("nombre") String nombre
                        , @RequestParam("descripcion") String descripcion) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Descripcion: " + descripcion);
        return "categoriasTrip/listCategoria";
    }*/


}




