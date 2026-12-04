package biblioteca;

public class Socio {
    private final String nombre;
    private final String correo;
    private final String telefono;

    public Socio(String nombre, String correo, String telefono) {
        if (!Validador.correoValido(correo)) {
            throw new IllegalArgumentException("Correo inválido: " + correo);
        }
        if (!Validador.telefonoValido(telefono)) {
            throw new IllegalArgumentException(
                    "Teléfono inválido: " + telefono + " (debe iniciar con 09 y tener 10 dígitos)");
        }
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }
}
