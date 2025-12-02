package CajeroAutomatico;
import java.util.Scanner;
public class Cajero {
    private double saldo = 1000.00; // Saldo inicial del usuario
    private Scanner scanner = new Scanner(System.in);

    public void iniciarCajero() {
        int opcion;

        System.out.println("=========================================");
        System.out.println("      BIENVENIDO AL CAJERO AUTOMÁTICO");
        System.out.println("=========================================");

        // Bucle DO-WHILE: se ejecuta al menos una vez y repite hasta que opcion sea 4
        do {
            mostrarMenu();

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                procesarOpcion(opcion);
            } else {
                System.out.println("\n⚠️ Error: Opción no válida. Por favor, introduce un número.");
                scanner.next(); // Limpia la entrada no válida
                opcion = 0; // Asigna un valor para continuar el bucle
            }

        } while (opcion != 4); // El bucle se repite mientras la opción NO sea Salir (4)

        System.out.println("\n👋 Gracias por usar el Cajero Automático. ¡Hasta pronto!");
        scanner.close(); // Cerramos el Scanner al salir del programa
    }

    // Método auxiliar para mostrar el menú
    private void mostrarMenu() {
        System.out.println("\n--- Menú de Opciones ---");
        System.out.println("1. Consultar Saldo");
        System.out.println("2. Depositar Dinero");
        System.out.println("3. Retirar Dinero");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Método para manejar las operaciones usando condicionales (switch)
    private void procesarOpcion(int opcion) {
        double monto;

        switch (opcion) {
            case 1:
                consultarSaldo();
                break;
            case 2:
                System.out.print("Ingrese la cantidad a depositar: ");
                if (scanner.hasNextDouble()) {
                    monto = scanner.nextDouble();
                    depositar(monto);
                } else {
                    System.out.println("🛑 Error: Cantidad no válida.");
                    scanner.next();
                }
                break;
            case 3:
                System.out.print("Ingrese la cantidad a retirar: ");
                if (scanner.hasNextDouble()) {
                    monto = scanner.nextDouble();
                    retirar(monto);
                } else {
                    System.out.println("🛑 Error: Cantidad no válida.");
                    scanner.next();
                }
                break;
            case 4:
                // El mensaje de salida se muestra después del bucle do-while
                break;
            default:
                System.out.println("\n⚠️ Opción inválida. Intente de nuevo.");
        }
    }

    // Operación 1: Consultar Saldo
    private void consultarSaldo() {
        System.out.printf("\n💰 Su saldo actual es: $%.2f\n", saldo);
    }

    // Operación 2: Depositar Dinero
    private void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.printf("✅ Depósito de $%.2f realizado con éxito.\n", monto);
            consultarSaldo();
        } else {
            System.out.println("🛑 Error: El monto a depositar debe ser positivo.");
        }
    }

    // Operación 3: Retirar Dinero
    private void retirar(double monto) {
        if (monto > 0) {
            if (monto <= saldo) {
                saldo -= monto;
                System.out.printf("✅ Retiro de $%.2f realizado con éxito.\n", monto);
                consultarSaldo();
            } else {
                System.out.println("🛑 Error: Saldo insuficiente.");
            }
        } else {
            System.out.println("🛑 Error: El monto a retirar debe ser positivo.");
        }
    }
}
