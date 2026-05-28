package Recursos;
import Errores.EstadoDisponiblidad;

import java.time.LocalDateTime;

public abstract class Recurso {
    public final String Codigo;
    public final String titulo;
    public LocalDateTime AnnoPublicacion;
    public EstadoDisponiblidad EstadoDisponibilidad;

    protected Recurso(String codigo, String titulo) {
        Codigo = codigo;
        this.titulo = titulo;
    }
    public LocalDateTime getAnnoPublicacion() {
        return AnnoPublicacion;
    }

    public abstract void prestar();

    public abstract void devolver();

}
