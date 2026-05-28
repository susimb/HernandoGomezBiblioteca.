package Recursos;

public class Libro extends Recurso{

    String autor;
    String ISBN;

    protected Libro(String codigo, String titulo) {
        super(codigo, titulo);
    }

    @Override
    public void prestar() {
        System.out.println(
                "Se prestara el libro"
        );
    }

    @Override
    public void devolver() {
        System.out.println(
                "Se devolvera el libro"
        );
    }
}
