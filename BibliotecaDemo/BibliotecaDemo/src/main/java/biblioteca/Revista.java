package biblioteca;

public class Revista extends Material {
    private static final double MULTA_POR_DIA = 0.25;

    private final int numeroEdicion;

    public Revista(String codigo, String titulo, int numeroEdicion) {
        super(codigo, titulo);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    @Override
    public String tipo() {
        return "Revista";
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return Math.max(0, diasRetraso) * MULTA_POR_DIA;
    }
}
