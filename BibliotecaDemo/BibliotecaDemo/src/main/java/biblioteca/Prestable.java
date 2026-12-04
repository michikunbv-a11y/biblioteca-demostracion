package biblioteca;

// INTERFAZ: define QUÉ se puede hacer, no CÓMO se hace.
// Cualquier clase que la implemente se compromete a tener estos métodos.
public interface Prestable {
    void prestar();

    void devolver();

    boolean estaDisponible();
}
