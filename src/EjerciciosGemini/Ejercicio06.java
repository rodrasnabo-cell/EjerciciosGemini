package EjerciciosGemini;

import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        final double IVA = 0.21;
        final double PI = Math.PI;
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el precio de tu producto (Ej. 25.45): ");
        String precio = sc.nextLine();

        System.out.println("Introduce la cantidad de unidades (Ej. 3): ");
        String cantidad = sc.nextLine();

        System.out.println("Introduce el radio de la caja circular (Ej. 7): ");
        String radio = sc.nextLine();

        try {
            double precioNum = Double.parseDouble(precio);
            int cantidadNum = Integer.parseInt(cantidad);
            double radioNum = Double.parseDouble(radio);

            double subTotal = precioNum * cantidadNum;
            double totalConIva = subTotal * (1 + IVA);

            int mediaEntera = (int) totalConIva / cantidadNum;
            double mediaExacta = (double) ((int) totalConIva) / cantidadNum;

            double area = PI * Math.pow(radioNum, 2);
            long areaRedondeada = Math.round(area);


            System.out.println("Subtotal: " + subTotal);
            System.out.printf("Total con IVA: %.2f%n" ,totalConIva);
            System.out.println("Precio medio entero: " + mediaEntera);
            System.out.println("Precio medio exacto: " + mediaExacta);
            System.out.println("El area es: " + area + " (redondeada: " + areaRedondeada + ")");

        } catch (NumberFormatException e) {
            System.out.println("Error: debes introducir valores numericos validos.");
        }

        sc.close();
    }
}
