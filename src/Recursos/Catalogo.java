package Recursos;

import Errores.EstadoDisponiblidad;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class Catalogo {
    List<Recurso> Disponible;

    public List<Recurso>
    generar(Recurso Recursos) {

        List<Recurso> generado =
                new ArrayList<>(Disponible);
        generado.sort(
                Comparator.comparing(
                        Recurso::getAnnoPublicacion
                ).reversed()
        );
        return generado;
    }

    private List<Recurso> EstadoDisponibilidad;

    public String getTitulo() {
        return getTitulo().toUpperCase();
    }

    @Override
    public String toString() {
        if (EstadoDisponibilidad == Disponible) {
            return "Recurso{" +
                    "Titulo=" + getTitulo() +
                    '}';
        } else
            return "No Disponible";
    }

    public void setEstadoDisponibilidad(EstadoDisponiblidad estadoDisponibilidad) {
        EstadoDisponibilidad = estadoDisponibilidad;
    }

    Contar cuantos recursos de un tipo dado están actualmente prestados.
}



