package CalculadoraPromedios;
import java.util.Scanner;
public class Promedio {
    private Scanner scanner = new Scanner(System.in);

    public void calcularPromedio() {
        int cantidadNotas;
        double sumaNotas = 0.0;

        System.out.println("🎓 Calculadora de Promedios de Calificaciones");

        // 1. Solicitar la cantidad de calificaciones
        do {
            System.out.print("Introduce cuántas calificaciones deseas ingresar (entero positivo): ");
            if (scanner.hasNextInt()) {
                cantidadNotas = scanner.nextInt();
                if (cantidadNotas <= 0) {
                    System.out.println("\n⚠️ Debe ingresar al menos una nota. Intente de nuevo.");
                }
            } else {
                System.out.println("\n🛑 Error: Entrada no válida. Por favor, introduce un número entero.");
                scanner.next(); // Limpia la entrada no válida
                cantidadNotas = 0; // Fuerza a repetir el bucle
            }
        } while (cantidadNotas <= 0);

        // 2. Usar un bucle 'for' para ingresar cada nota
        for (int i = 1; i <= cantidadNotas; i++) {
            double nota;
            boolean entradaValida = false;

            // Bucle interno para asegurar que la nota ingresada sea un número
            while (!entradaValida) {
                System.out.printf("  Ingresa la calificación %d de %d: ", i, cantidadNotas);
                if (scanner.hasNextDouble()) {
                    nota = scanner.nextDouble();
                    // Opcional: podrías validar aquí que la nota esté en un rango 0-10, por ejemplo.
                    sumaNotas += nota;
                    entradaValida = true;
                } else {
                    System.out.println("⚠️ Entrada no válida. Por favor, introduce un valor numérico para la nota.");
                    scanner.next(); // Limpia la entrada
                }
            }
        }

        // 3. Calcular el promedio
        double promedioFinal = sumaNotas / cantidadNotas;

        // 4. Mostrar el resultado y la evaluación
        mostrarResultado(promedioFinal);

        scanner.close();
    }

    /**
     * Muestra el promedio y la evaluación según los criterios.
     */
    private void mostrarResultado(double promedio) {
        String mensaje;

        if (promedio >= 8.0) {
            mensaje = "Excelente";
        } else if (promedio >= 6.0) { // Entre 6 y 7.9 (porque 8 o más es Excelente)
            mensaje = "Aprobado";
        } else { // Menor a 6
            mensaje = "Reprobado";
        }

        System.out.println("\n=========================================");
        System.out.printf("   Promedio Final: %.2f\n", promedio);
        System.out.printf("   EVALUACIÓN: %s\n", mensaje);
        System.out.println("=========================================");
    }
}
