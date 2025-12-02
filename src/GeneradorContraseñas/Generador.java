package GeneradorContraseñas;
import java.util.Random;
import java.util.Scanner;
public class Generador {
    private static final String CARACTERES_PERMITIDOS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + // Mayúsculas
                    "abcdefghijklmnopqrstuvwxyz" + // Minúsculas
                    "0123456789" +                 // Números
                    "!@#$%^&*()-_=+[]{}|;:,.<>?";  // Caracteres especiales

    // Objeto Random para seleccionar caracteres aleatorios
    private Random random = new Random();

    public void ejecutarGenerador() {
        Scanner scanner = new Scanner(System.in);
        int longitud;

        System.out.println("🔐 Generador de Contraseñas Aleatorias");

        // 2. Solicitar la longitud de la contraseña
        do {
            System.out.print("Introduce la longitud deseada para la contraseña (mínimo 8): ");

            if (scanner.hasNextInt()) {
                longitud = scanner.nextInt();
                if (longitud < 8) {
                    System.out.println("\n⚠️ La longitud mínima recomendada es 8. Intente de nuevo.");
                }
            } else {
                System.out.println("\n🛑 Error: Entrada no válida. Por favor, introduce un número entero.");
                scanner.next(); // Limpia la entrada no válida
                longitud = 0; // Fuerza a repetir el bucle
            }
        } while (longitud < 8);

        // 3. Generar la contraseña
        String password = generarContrasena(longitud);

        // 4. Mostrar el resultado
        System.out.println("\n----------------------------------------");
        System.out.println("✅ Contraseña generada (" + longitud + " caracteres):");
        System.out.println("   " + password);
        System.out.println("----------------------------------------");

        scanner.close();
    }

    /**
     * Método principal para construir la contraseña usando un bucle.
     */
    private String generarContrasena(int longitud) {
        // Usamos StringBuilder para construir eficientemente la cadena
        StringBuilder sb = new StringBuilder(longitud);
        int maxIndex = CARACTERES_PERMITIDOS.length();

        // Bucle FOR para repetir la selección de caracteres hasta alcanzar la longitud
        for (int i = 0; i < longitud; i++) {

            // Genera un índice aleatorio dentro del rango de CARACTERES_PERMITIDOS
            int indiceAleatorio = random.nextInt(maxIndex);

            // Obtiene el caracter en esa posición y lo añade a la contraseña
            char caracter = CARACTERES_PERMITIDOS.charAt(indiceAleatorio);
            sb.append(caracter);
        }

        return sb.toString();
    }
}
