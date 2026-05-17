package com.claseafe.proymvc01.controller;



import java.util.List;
import java.util.LinkedList;
import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.service.ITripService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;




@Controller
public class HomeController {

@Autowired
private ITripService tripService;

    @GetMapping("/")
    public String mostrarHome(Model model) {

        List<Trip> lista = tripService.buscarTodos();
        model.addAttribute("trips", lista);
        return "home";

        /*String trip= "Rapel en el Volvan";
        Date FechaPublicacion= new Date();
        double costo= 5.0;
        boolean vigente = true;

        model.addAttribute("mensaje", "Hola mundo");
        model.addAttribute("mensaje2", "Categorias de productos");
        model.addAttribute("fecha", new Date());
        model.addAttribute("trip", trip);
        model.addAttribute("fechaPublicacion", FechaPublicacion);
        model.addAttribute("costo", costo);
        model.addAttribute("vigente", vigente);
        return "home";*/


    }

    @GetMapping("/listado")
    public String mostrarListado(Model model) {
        List<String> lista = new LinkedList<String>();
        lista.add("En la montaña");
        lista.add("En la ciudad");
        lista.add("En los pueblos");
        lista.add("En las playas");
        model.addAttribute("listadoTrips", lista);
        return "listado";
    }
    

    /*@GetMapping("/detalle")
    public String mostrarDetalle(Model model){
        Trip trip = new Trip();
        trip.setNombre("Rapel en Volcatenando");
        trip.setDescripcion("Aventa rapel en im circuito conectadoen las...");
        trip.setFecha(new Date());
        trip.setCosto(10.0);
        model.addAttribute("trip", trip);
        return "detalle";

}*/
/*private List<Trip> getTips() {
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
    List<Trip> lista = new LinkedList<Trip>();
    
    
    
    return lista;
}*/



@GetMapping("/tabla")
public String mostrarTabla(Model model) {
    List<Trip> lista = tripService.buscarTodos();
    model.addAttribute("trips", lista);
    return "tabla";
}

@GetMapping("/view/{id}")
public String verDetalle(@PathVariable("id") int idTrip, Model model) {
    Trip trip = tripService.buscaPorId(idTrip);
    System.out.println("Id de Trip es: " + idTrip);
    model.addAttribute("trip", trip);
    
    return "detalle";
}


}
