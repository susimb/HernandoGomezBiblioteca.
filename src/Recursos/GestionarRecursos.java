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
                        ,
                        correo,
                        password,
                        "Azul"
                );

            case REVISTA:

                return new Moderador(
                        username,
                        correo,
                        password
                );

            default:

                throw new IllegalArgumentException(
                        "Tipo no valido"
                );
        }
    }
}
    eliminar recursos.
    Buscar por código y por fragmento de título sin distinguir mayúsculas.
    Listar únicamente los recursos disponibles para préstamo.

