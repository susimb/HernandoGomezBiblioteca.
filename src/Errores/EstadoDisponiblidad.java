package Errores;

import Recursos.Recurso;

import java.util.List;

public enum EstadoDisponiblidad implements List<Recurso> {
    Disponible,
    Prestado,
    Inexistente,
}
