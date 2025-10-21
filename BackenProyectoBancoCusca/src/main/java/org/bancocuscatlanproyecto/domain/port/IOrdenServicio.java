package org.bancocuscatlanproyecto.domain.port;
import org.bancocuscatlanproyecto.domain.model.Orden;

public interface IOrdenServicio {
    // Guarda una nueva orden o actualiza una existente
    Orden save(Orden orden);

    // Devuelve toda la órden registrada por el id
    Orden findByID(Integer id);

    // Devuelve todas las órdenes registradas en la base de datos
    Iterable<Orden> findAll();

    // Devuelve todas las órdenes registradas por id de usuario
    Iterable<Orden> findByUserId(Integer userId);


    //Actualiza el estado de la orden
    void updateOrdenById(Integer id,String estado);



}
