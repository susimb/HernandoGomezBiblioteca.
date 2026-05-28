package Recursos;

public class GestionarRecursos {
    public static Recurso crearRecurso(
            TipoRecurso tipo)
    {
        switch (tipo) {

            case RECURSODIGITAL:
                return new RecursoDigital(
                        Codigo,
                        titulo,
                        URLAcceso
                );
            case LIBRO:
                return new Libro(
                        Codigo,
                        titulo,
                        ISBN,
                        Autor
                );

            case REVISTA:

                return new Revista(
                        Codigo,
                        titulo,
                        NumeroEdicion,
                        Editorial
                );

            default:

                throw new IllegalArgumentException(
                        "Tipo no valido"
                );
        }
    }
}

