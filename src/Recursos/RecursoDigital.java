package Recursos;

public class RecursoDigital extends Recurso{
    String URLAcceso;

    protected RecursoDigital(String codigo, String titulo) {
        super(codigo, titulo);
    }

    @Override
    public void prestar() {
        System.out.println(
                "Se prestara el Recurso Digital"
        );

    }

    @Override
    public void devolver() {
        System.out.println(
                "Se devolvera el Recurso Digital"
        );
    }
}
