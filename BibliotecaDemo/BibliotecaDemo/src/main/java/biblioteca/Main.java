package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1) POLIMORFISMO: una lista de Material guarda Libros y Revistas.
        System.out.println("=== 1. CATALOGO (clase abstracta + polimorfismo) ===");
        List<Material> catalogo = new ArrayList<>();
        catalogo.add(new Libro("LIB-001", "Cien años de soledad", "Gabriel García Márquez"));
        catalogo.add(new Libro("LIB-002", "El principito", "Antoine de Saint-Exupéry"));
        catalogo.add(new Revista("REV-010", "National Geographic", 245));

        for (Material m : catalogo) {
            System.out.println(m);
        }

        // 2) INTERFAZ: todos se pueden prestar y devolver.
        System.out.println("\n=== 2. PRESTAMOS (interfaz Prestable) ===");
        Material primero = catalogo.get(0);
        primero.prestar();
        System.out.println("Después de prestar: " + primero);

        try {
            primero.prestar(); // ya está prestado
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        primero.devolver();
        System.out.println("Después de devolver: " + primero);

        // 3) Cada hija calcula la multa a su manera (método abstracto).
        System.out.println("\n=== 3. MULTA POR 4 DIAS DE RETRASO ===");
        for (Material m : catalogo) {
            System.out.printf("%-8s %-24s $%.2f%n",
                    m.tipo(), m.getTitulo(), m.calcularMulta(4));
        }

        // 4) REGEX: validar formatos.
        System.out.println("\n=== 4. REGEX: CODIGOS ===");
        String[] codigos = {"LIB-001", "lib-001", "LIB001", "LIBR-001", "REV-10"};
        for (String c : codigos) {
            System.out.printf("%-10s -> %s%n", c, Validador.codigoValido(c) ? "VALIDO" : "INVALIDO");
        }

        System.out.println("\n=== 5. REGEX: CORREOS ===");
        String[] correos = {"ana@correo.com", "ana@correo", "@correo.com", "ana.perez@uda.edu.ec"};
        for (String c : correos) {
            System.out.printf("%-22s -> %s%n", c, Validador.correoValido(c) ? "VALIDO" : "INVALIDO");
        }

        System.out.println("\n=== 6. REGEX: TELEFONOS ===");
        String[] telefonos = {"0991234567", "0891234567", "099123456", "09912345678"};
        for (String t : telefonos) {
            System.out.printf("%-13s -> %s%n", t, Validador.telefonoValido(t) ? "VALIDO" : "INVALIDO");
        }

        // 7) Los constructores usan el regex y lanzan error si el dato es inválido.
        System.out.println("\n=== 7. CREAR OBJETOS CON DATOS INVALIDOS ===");
        try {
            new Libro("ABC123", "Libro con código malo", "Autor");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new Socio("Ana Pérez", "ana@correo.com", "123");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        Socio socio = new Socio("Ana Pérez", "ana@correo.com", "0991234567");
        System.out.println("Socio creado: " + socio.getNombre() + " - " + socio.getCorreo());
    }
}
