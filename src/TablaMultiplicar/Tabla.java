package TablaMultiplicar;
import java.util.Scanner;
public class Tabla {
    public void generar() { // MÉTODO QUE EJECUTA EL TRABAJO
        Scanner scanner = new Scanner(System.in);
        int numero;

        // Bucle do-while para la VALIDACIÓN: con esto aseguro que el número esté entre 1 y 10.
        do {
            System.out.println("🔢 Tabla de Multiplicar Interactiva");
            System.out.print("Introduce un número entero (del 1 al 10): ");

            if (scanner.hasNextInt()) {
                numero = scanner.nextInt();

                if (numero < 1 || numero > 10) {
                    System.out.println("\n⚠️ Error: El número debe estar entre 1 y 10. Intenta de nuevo.");
                }
            } else {
                System.out.println("\n🛑 Error: Entrada no válida. Por favor, introduce un número.");
                scanner.next(); // Limpia el buffer
                numero = 0; // Fuerza a repetir el bucle
            }

        } while (numero < 1 || numero > 10);

        System.out.println("\n--- Tabla del " + numero + " ---");

        // Inicialización para el bucle while
        int multiplicador = 1;

        // Bucle WHILE para generar la tabla hasta 10
        while (multiplicador <= 10) {
            int resultado = numero * multiplicador;

            // Imprimir el resultado
            System.out.printf("%d x %d = %d\n", numero, multiplicador, resultado);

            // Actualización de la condición (paso esencial en el bucle while)
            multiplicador++;
        }

        scanner.close();
        System.out.println("---------------------------");
    }
}
