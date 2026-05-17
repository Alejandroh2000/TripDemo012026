package com.claseafe.proymvc01.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.validation.BindingResult;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import com.claseafe.proymvc01.service.ITripService;
import com.claseafe.proymvc01.model.Trip;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.claseafe.proymvc01.service.ICategoriaService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;





@Controller
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private ITripService tripService;

    @Autowired
    private ICategoriaService serviceCategorias;

    @GetMapping("/view/{id}")
    public String verDetalle(@PathVariable("id") int idTrip, Model model) {
        Trip trip = tripService.buscaPorId(idTrip);
        System.out.println("Trip es " + trip);
        model.addAttribute("trip", trip);

            return "trips/detalle";
    }

    @GetMapping("/index")
public String mostrarIndex(Model model) {
    model.addAttribute("trips", tripService.buscarTodos());
    return "trips/listTrips";
}   

    @GetMapping("/create")
public String crear(Trip trip,Model model) {
    model.addAttribute("categorias", serviceCategorias.buscarTodas());
    return "trips/formTrip";
}


    @PostMapping("/save")
    public String guardar(Trip trip, BindingResult result, RedirectAttributes attributes) {
        if (result.hasErrors()) {
        for (ObjectError error: result.getAllErrors()) {
            System.out.println(error.getDefaultMessage());
        }
        return "trips/formTrip";
    }

    
    tripService.guardar(trip);
attributes.addFlashAttribute("msg", "El trip fue guardado");
    return "redirect:/trips/index";
    }
    
@InitBinder
public void initBinder(WebDataBinder webDataBinder) {
	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	webDataBinder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, false));

    }

    @GetMapping("/edit/{id}")
public String editar(@PathVariable Integer id, Model model) {
    model.addAttribute("trip", tripService.buscaPorId(id));
    model.addAttribute("categorias", serviceCategorias.buscarTodas());
    return "trips/formTrip";
}

@GetMapping("/delete/{id}")
public String eliminar(@PathVariable Integer id, RedirectAttributes attributes) {
    tripService.guardar(tripService.buscaPorId(id)); // temporal
    attributes.addFlashAttribute("msg", "El trip fue eliminado");
    return "redirect:/trips/index";
}



}

