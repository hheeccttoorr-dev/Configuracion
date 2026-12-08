// Clase de prueba
public class MainConfiguracion {
    public static void main(String[] args) {

        // Los tres casos del enunciado
        String[] textos = {"8080", "abc", "70000"};

        for (String texto : textos) {
            try {
                System.out.println("Puerto leído: " + Configuracion.leerPuerto(texto));
            } catch (ConfiguracionException e) {
                // Mostramos el mensaje y la causa, si la hay
                System.out.println("Mensaje: " + e.getMessage());
                System.out.println("Causa: " + e.getCause());
                if (e.getCause() != null) {
                    System.out.println("Tipo de la causa: " + e.getCause().getClass().getSimpleName());
                }
            }
        }

        /*
         ¿Qué es una excepción encadenada?
         Una excepción nueva que guarda dentro la excepción original que la provocó.

         ¿Para qué sirve getCause()?
         Para recuperar esa excepción original (devuelve null si no hay).

         ¿Qué perderíamos si lanzásemos una nueva excepción sin conservar la causa?
         El tipo del error original, su mensaje y la traza que indica dónde falló.

         ¿Por qué ConfiguracionException es comprobada?
         Porque hereda de Exception: una configuración mal escrita es un error previsible
         y así el compilador obliga a tratarlo.
         */
    }
}
