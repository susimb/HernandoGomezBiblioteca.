package Recursos;

public class Revista extends Recurso{
    int NumeroEdicion;
    String Editorial;

    protected Revista(String codigo, String titulo) {
        super(codigo, titulo);
    }

    @Override
    public void prestar() {
        System.out.println(
                "Se prestara la Revista"
        );
    }

    @Override
    public void devolver() {
        System.out.println(
                "Se devolvera la Revista"
        );
    }
}
