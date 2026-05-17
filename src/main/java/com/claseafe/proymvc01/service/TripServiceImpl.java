package com.claseafe.proymvc01.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.claseafe.proymvc01.model.Trip;

@Service

public class TripServiceImpl implements ITripService {

    List<Trip> lista = null;
    
    public TripServiceImpl() {

    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
    lista = new LinkedList<Trip>();
    
    try {
        Trip trip1 = new Trip();
        trip1.setId(1);
        trip1.setNombre("Rapel en Volcatenando");
        trip1.setDescripcion("Hacer rapel en los circuitos de Volcatenango");
        trip1.setFecha(sdf.parse("10-05-2022"));
        trip1.setCosto(5.0);
        trip1.setDestacado(1);
        trip1.setCalificacion(8);
        trip1.setImagen("trip01.png");

        Trip trip2 = new Trip();
        trip2.setId(2);
        trip2.setNombre("Deslizadero en El picnic");
        trip2.setDescripcion("Deslizarte en un divertido tobogán sobre la colina");
        trip2.setFecha(sdf.parse("10-05-2022"));
        trip2.setCosto(5.0);
        trip2.setDestacado(1);
        trip2.setCalificacion(5);
        trip2.setImagen("trip02.png");

        Trip trip3 = new Trip();
        trip3.setId(3);
        trip3.setNombre("Comida y Flores");
        trip3.setDescripcion("Disfrutar de un amplio jardín el cual podrás comprar");
        trip3.setFecha(sdf.parse("10-05-2022"));
        trip3.setCosto(1.0);
        trip3.setDestacado(0);
        trip3.setCalificacion(3);
        trip3.setImagen("trip03.png");

        Trip trip4 = new Trip();
        trip4.setId(4);
        trip4.setNombre("Surf en El Tunco");
        trip4.setDescripcion("Clases de surf en las mejores olas del país.");
        trip4.setFecha(sdf.parse("18-03-2022"));
        trip4.setCosto(20.0);
        trip4.setDestacado(1);
        trip4.setCalificacion(8);
        trip4.setImagen("trip4.jpg");

        Trip trip5 = new Trip();
        trip5.setId(5);
        trip5.setNombre("Ruta de las Flores");
        trip5.setDescripcion("Tour por los pueblos de occidente.");
        trip5.setFecha(sdf.parse("20-03-2022"));
        trip5.setCosto(16.0);
        trip5.setDestacado(0);
        trip5.setCalificacion(4);
        trip5.setImagen("trip5.jpg");

        Trip trip6 = new Trip();
        trip6.setId(6);
        trip6.setNombre("Lago de Coatepeque");
        trip6.setDescripcion("Paseo en lancha y almuerzo con vista al lago.");
        trip6.setFecha(sdf.parse("15-03-2022"));
        trip6.setCosto(15.0);
        trip6.setDestacado(1);
        trip6.setCalificacion(7);
        trip6.setImagen("trip6.jpg");


        Trip trip7 = new Trip();
        trip7.setId(7);
        trip7.setNombre("Tour en Joya de Cerén");
        trip7.setDescripcion("Visita guiada a la \"Pompeya de América\" para conocer la cultura Maya.");
        trip7.setFecha(sdf.parse("18-03-2022"));
        trip7.setCosto(12.0);
        trip7.setDestacado(1);
        trip7.setCalificacion(4);
        trip7.setImagen("trip7.jpg");

        Trip trip8 = new Trip();
        trip8.setId(8);
        trip8.setNombre("Caminatas");
        trip8.setDescripcion("Disfruta hacer senderismo por las montañas chalatecas");
        trip8.setFecha(sdf.parse("01-02-2022"));
        trip8.setCosto(10.0);
        trip8.setDestacado(1);
        trip8.setCalificacion(4);
        trip8.setImagen("trip8.jpg");

        lista.add(trip1);
        lista.add(trip2);
        lista.add(trip3);
        lista.add(trip4);
        lista.add(trip5);
        lista.add(trip6);
        lista.add(trip7);
        lista.add(trip8);

    } catch (ParseException e) {
        System.out.println(e.getMessage());
    }
    
    }


    @Override
    public List<Trip> buscarTodos() {
        return lista;
    }  
    
    @Override
    public Trip buscaPorId(Integer idTrip) {
        for (Trip trip : lista) {
            if (trip.getId() == idTrip) 
                return trip;
            
        }
        return null;
    
}
@Override
public void guardar(Trip trip) {

    lista.add(trip);

}

@Override
public void eliminar(Integer id) {
    lista.removeIf(t -> t.getId() == id);
}

}

