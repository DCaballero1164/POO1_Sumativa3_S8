package cl.salmontt.data;

import cl.salmontt.model.*;

import java.util.ArrayList;
import java.util.List;


public class GestorEntidades {

    // Atributo de la clase (lista polimórfica)
    private List<Registrable> entidades;

    // Constructor de entidades
    public GestorEntidades(){

        entidades = new ArrayList<>();

        //Entidades en Operaciones
        //Centros de cultivo
        entidades.add(new CentroCultivo("Centro-Tenglo","Puerto Montt",1800));
        entidades.add(new CentroCultivo("Centro-Pargua","Calbuco",1100));
        entidades.add(new CentroCultivo("Centro-Curacautin","Curacautin",1200));

        //Plantas de proceso
        entidades.add(new PlantaProceso("Planta-Quellon","Quellon",100));
        entidades.add(new PlantaProceso("Planta-Dalcahue","Dalcahue",200));
        entidades.add(new PlantaProceso("Planta-Queilen","Queilen",300));

        // Personas
        entidades.add(new Empleado("Alan Brito", "Supervisor","abr@mail.com"));
        entidades.add(new Proveedor("FullWater","Suministro de Agua","fullwater@mail.com"));

    }

    // Metodo que retorna la lista polimórfica
    public List<Registrable> ConsultarEntidades() {
        return entidades; //retorna la lista de entidades
    }

    // Metodo para agregar una entidad
    public void agregarEntidade(Registrable entidad){
        entidades.add(entidad);
    }

}
