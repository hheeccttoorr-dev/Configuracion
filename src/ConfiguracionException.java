// Excepción comprobada con dos constructores
public class ConfiguracionException extends Exception {

    // Sin causa
    public ConfiguracionException(String mensaje) {
        super(mensaje);
    }

    // Con la excepción original como causa
    public ConfiguracionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
