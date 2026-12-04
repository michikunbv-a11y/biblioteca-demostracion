package biblioteca;

public class Libro extends Material {
    private static final double MULTA_POR_DIA = 0.50;

    private final String autor;

    public Libro(String codigo, String titulo, String autor) {
        super(codigo, titulo);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String tipo() {
        return "Libro";
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return Math.max(0, diasRetraso) * MULTA_POR_DIA;
    }
}
