package biblioteca;

// CLASE ABSTRACTA: tiene datos y métodos comunes, pero no se puede instanciar.
// Obliga a las hijas a implementar los métodos abstractos.
public abstract class Material implements Prestable {
    private final String codigo;
    private final String titulo;
    private boolean disponible = true;

    public Material(String codigo, String titulo) {
        if (!Validador.codigoValido(codigo)) {
            throw new IllegalArgumentException(
                    "Código inválido: " + codigo + " (formato esperado: ABC-123)");
        }
        this.codigo = codigo;
        this.titulo = titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    // Métodos de la interfaz, ya implementados una sola vez para todas las hijas.
    @Override
    public void prestar() {
        if (!disponible) {
            throw new IllegalStateException("El material " + codigo + " ya está prestado.");
        }
        disponible = false;
    }

    @Override
    public void devolver() {
        disponible = true;
    }

    @Override
    public boolean estaDisponible() {
        return disponible;
    }

    // Métodos abstractos: cada hija define su propia versión.
    public abstract String tipo();

    public abstract double calcularMulta(int diasRetraso);

    @Override
    public String toString() {
        return tipo() + " [" + codigo + "] " + titulo
                + (disponible ? " - Disponible" : " - Prestado");
    }
}
