package biblioteca;

import java.util.regex.Pattern;

// REGEX: expresiones regulares para validar formatos de texto.
public class Validador {

    // 3 letras mayúsculas, guion y 3 dígitos. Ejemplo: LIB-001
    private static final Pattern CODIGO = Pattern.compile("^[A-Z]{3}-\\d{3}$");

    // texto + @ + uno o más dominios con punto + extensión. Ejemplo: ana@uda.edu.ec
    private static final Pattern CORREO = Pattern.compile("^[\\w.+-]+@([\\w-]+\\.)+[a-z]{2,}$");

    // Celular ecuatoriano: empieza con 09 y tiene 10 dígitos. Ejemplo: 0991234567
    private static final Pattern TELEFONO = Pattern.compile("^09\\d{8}$");

    private Validador() {
        // Clase de utilidad: no se instancia.
    }

    public static boolean codigoValido(String codigo) {
        return codigo != null && CODIGO.matcher(codigo).matches();
    }

    public static boolean correoValido(String correo) {
        return correo != null && CORREO.matcher(correo).matches();
    }

    public static boolean telefonoValido(String telefono) {
        return telefono != null && TELEFONO.matcher(telefono).matches();
    }
}
