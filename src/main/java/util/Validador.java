package util;

import model.Usuario;

public class Validador {

    public static final int MAX_PRESTAMOS = 3;

    public static boolean validarUsuario(Usuario usuario) {
        return usuario != null
                && usuario.getNombre() != null
                && !usuario.getNombre().isBlank();
    }

    public static boolean puedePrestar(int prestamosActivos) {
        return prestamosActivos < MAX_PRESTAMOS;
    }
}
