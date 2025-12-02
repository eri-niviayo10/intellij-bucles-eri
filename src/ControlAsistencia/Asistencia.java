package ControlAsistencia;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Asistencia {
    private List<String> presentes = new ArrayList<>();
    private List<String> ausentes = new ArrayList<>();

    private Scanner scanner = new Scanner(System.in);

    public void registrarAsistencia() {
        int totalEstudiantes;

        System.out.println("📝 Control de Asistencia en Clase");

        // 1. Solicitar el número total de estudiantes (con validación)
        do {
            System.out.print("Introduce el número total de estudiantes en la clase (entero positivo): ");
            if (scanner.hasNextInt()) {
                totalEstudiantes = scanner.nextInt();
                if (totalEstudiantes <= 0) {
                    System.out.println("\n⚠️ El número de estudiantes debe ser un entero positivo. Intenta de nuevo.");
                }
            } else {
                System.out.println("\n🛑 Error: Entrada no válida. Por favor, introduce un número entero.");
                scanner.next(); // Limpia la entrada no válida
                totalEstudiantes = 0; // Fuerza a repetir el bucle
            }
        } while (totalEstudiantes <= 0);

        // Consumir la línea pendiente después de nextInt() para que nextLine() funcione bien
        scanner.nextLine();

        System.out.println("\n--- Iniciando Registro de Asistencia ---");

        // 2. Usar un bucle 'for' para registrar la asistencia de cada estudiante
        for (int i = 1; i <= totalEstudiantes; i++) {
            System.out.printf("\nEstudiante %d/%d:\n", i, totalEstudiantes);

            // Solicitar nombre
            System.out.print("  Nombre completo: ");
            String nombre = scanner.nextLine();

            // Solicitar estado (Presente/Ausente) con validación
            String estado;
            do {
                System.out.print("  ¿Está Presente (P) o Ausente (A)? ");
                estado = scanner.nextLine().trim().toUpperCase();

                if (!estado.equals("P") && !estado.equals("A")) {
                    System.out.println("⚠️ Respuesta no válida. Usa 'P' para Presente o 'A' para Ausente.");
                }
            } while (!estado.equals("P") && !estado.equals("A"));

            // 3. Guardar el nombre en la lista correspondiente
            if (estado.equals("P")) {
                presentes.add(nombre);
            } else { // estado.equals("A")
                ausentes.add(nombre);
            }
        }

        // 4. Mostrar la lista completa de estudiantes
        mostrarResultados();

        scanner.close();
    }

    /**
     * Muestra las listas finales de estudiantes presentes y ausentes.
     */
    private void mostrarResultados() {
        System.out.println("\n=========================================");
        System.out.println("      RESUMEN FINAL DE ASISTENCIA");
        System.out.println("=========================================");

        // Lista de Presentes
        System.out.printf("\n✅ ESTUDIANTES PRESENTES (%d):\n", presentes.size());
        if (presentes.isEmpty()) {
            System.out.println("  Ningún estudiante presente.");
        } else {
            for (String nombre : presentes) {
                System.out.println("  - " + nombre);
            }
        }

        // Lista de Ausentes
        System.out.printf("\n❌ ESTUDIANTES AUSENTES (%d):\n", ausentes.size());
        if (ausentes.isEmpty()) {
            System.out.println("  Ningún estudiante ausente.");
        } else {
            for (String nombre : ausentes) {
                System.out.println("  - " + nombre);
            }
        }

        System.out.println("\n=========================================");
    }
}
