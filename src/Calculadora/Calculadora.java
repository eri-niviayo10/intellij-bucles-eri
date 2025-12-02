package Calculadora;
import java.util.Scanner;

// Clase de lógica
public class Calculadora {

    // Método que contiene el trabajo principal
    public void calcularDescuentos() { // RECOMENDACIÓN: Usar este nombre de método
        Scanner scanner = new Scanner(System.in);
        // ... (el resto de tu lógica de descuento es correcta) ...

        System.out.println("🏷️ Calculadora de Descuentos");
        System.out.print("Introduce el precio original del producto: ");

        double precioOriginal;

        try {
            precioOriginal = scanner.nextDouble();
        } catch (java.util.InputMismatchException e) {
            System.out.println("\n🛑 Error: Por favor, introduce un número válido para el precio.");
            scanner.close();
            return;
        }

        if (precioOriginal <= 0) {
            System.out.println("\n🛑 Error: El precio debe ser un valor positivo.");
            scanner.close();
            return;
        }

        System.out.println("\n--- Precios con Descuento ---");

        // Bucle 'for' que va de 10 a 50, incrementando de 10 en 10
        for (int porcentajeDescuento = 10; porcentajeDescuento <= 50; porcentajeDescuento += 10) {

            double factorDescuento = (double) porcentajeDescuento / 100.0;

            double precioFinal = precioOriginal * (1.0 - factorDescuento);

            System.out.printf("Con %d%% de descuento: Precio final = %.2f\n",
                    porcentajeDescuento,
                    precioFinal);
        }

        scanner.close();
        System.out.println("--------------------------------");
    }
}