package biblioteca;

import java.util.regex.Pattern;


public class Validador {

 
    private static final Pattern CODIGO = Pattern.compile("^[A-Z]{3}-\\d{3}$");

    private static final Pattern CORREO = Pattern.compile("^[\\w.+-]+@([\\w-]+\\.)+[a-z]{2,}$");

    private static final Pattern TELEFONO = Pattern.compile("^09\\d{8}$");

    private Validador() {
      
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
