package RegistradoraComidasRapidas;

import java.util.Scanner;

public class ComidasRapidas { // <--- Nombre de mi clase

    // Método que contiene la lógica, sin ser el 'main'
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        double totalCuenta = 0.0;
        int opcion;

        System.out.println("=================================================");
        System.out.println("       CAJA REGISTRADORA DE COMIDA RÁPIDA");
        System.out.println("=================================================");

        // Bucle do-while
        do {
            // ... (El resto del código de Menú, Switch y manejo de opciones)
            System.out.println("\n--- Menú ---");
            System.out.println("1. Hamburguesa ($50.00)");
            // ... (Opciones 2 y 3)
            System.out.println("4. Mostrar Total y Pagar");
            System.out.println("5. Salir (Cancelar Pedido)");
            System.out.printf("Seleccione una opción (Total actual: $%.2f): ", totalCuenta);

            // Lógica de lectura y switch
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                scanner.next();
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1: totalCuenta += 50.00; System.out.printf("Hamburguesa añadida. Nuevo Total: $%.2f%n", totalCuenta); break;
                case 2: totalCuenta += 30.00; System.out.printf("Papas añadidas. Nuevo Total: $%.2f%n", totalCuenta); break;
                case 3: totalCuenta += 20.00; System.out.printf("Refresco añadido. Nuevo Total: $%.2f%n", totalCuenta); break;
                case 4:
                    if (totalCuenta > 0) {
                        manejarPago(scanner, totalCuenta);
                    }
                    opcion = 5;
                    break;
                case 5:
                    System.out.println("Saliendo del sistema. Pedido cancelado.");
                    break;
                default:
                    System.out.println("Opción no reconocida.");
                    break;
            }

        } while (opcion != 5);

        scanner.close();
    } // Fin de iniciar()

    private void manejarPago(Scanner scanner, double total) {
        // ... (Tu función manejarPago)
        System.out.println("\n--- Procesando Pago ---");
        System.out.printf("El total a pagar es: $%.2f%n", total);
        double pago = 0.0;
        // Bucle para asegurar que el pago sea suficiente (do-while)
        do {
            System.out.print("Ingrese la cantidad con la que paga: $");
            if (scanner.hasNextDouble()) {
                pago = scanner.nextDouble();
                if (pago < total) { System.out.println("Error: Pago insuficiente."); }
            } else { scanner.next(); pago = 0.0; }
        } while (pago < total);

        double cambio = pago - total;
        System.out.printf("Cambio a entregar: $%.2f%n", cambio);
    }
}