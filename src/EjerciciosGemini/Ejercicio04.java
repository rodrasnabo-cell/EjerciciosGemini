package EjerciciosGemini;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalVentas = 0;
        double totalRecaudado = 0.0;
        double ventaAlta = 0.0;
        int ventasGrandes = 0;
        double venta = 0.0;

        do {
            System.out.println("Introduzca el valor de su pedido");
            venta = sc.nextDouble();
            if (venta ==-1 ) {
                System.out.println("Saliendo del programa");
            } else if (venta> 0) {
                totalVentas = totalVentas + 1;
                totalRecaudado = totalRecaudado + venta;
                if (venta > 50) {
                    ventasGrandes = ventasGrandes + 1;
                }
                if (venta > ventaAlta) {
                    ventaAlta = venta;

                }

            } else {
                System.out.println("Cantidad invalida por favor introduzca un precio superior a 0");
            }




        } while (venta != -1);
        if (totalRecaudado >= 200) {
            System.out.println("Se ha cumplido el objetivo  diario, a continuacion el resumen del dia:");
        } else {
            System.out.println("No se ha cumplido el objetivo, han faltado " + (200 - totalRecaudado) + " A continuacion el resumen del dia:");
        }
        System.out.println("Saliendo del programa");
        System.out.println("El total de ventas es: " + totalVentas);
        System.out.println("El total recaudado es: " + totalRecaudado);
        System.out.println("La venta mas alta ha sido: " + ventaAlta);
        System.out.println("La cantidad de ventas superiores a 50$ han sido: " + ventasGrandes);

    }
}
