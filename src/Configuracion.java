public class Configuracion {

    // Convierte el texto en un número de puerto válido
    public static int leerPuerto(String texto) throws ConfiguracionException {
        int puerto;

        // Si no es un entero, lanzamos nuestra excepción guardando la original
        try {
            puerto = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ConfiguracionException("Puerto no válido: " + texto, e);
        }

        // Si está fuera de rango, lanzamos la excepción sin causa
        if (puerto < 1 || puerto > 65535) {
            throw new ConfiguracionException("Puerto fuera del rango 1-65535: " + puerto);
        }

        return puerto;
    }
}
