package EjerciciosGemini;

import java.util.Scanner;

public class Ejercicio05 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("Introduce la opcion");
            opcion = sc.nextInt();
            if (opcion > 3 || opcion < 1) {
                System.out.println("Opcion incorrecta por favor escriba un valor valido");

            }


        } while (opcion < 1 || opcion > 3);
        sc.nextLine();
        String texto = sc.nextLine();
        do {
            System.out.println("Introduce una palabra o frase: ");
            texto = sc.nextLine();
            if (texto.trim().isEmpty()) {
                System.out.println("El texto no puede estar vacio.");
            }
        } while (texto.trim().isEmpty());

        switch (opcion) {
            case 1:
                System.out.println(texto.length() + texto.charAt(0));
                break;
            case 2:
                System.out.println(texto.toUpperCase());
                if (texto.toLowerCase().contains("java")) {
                    System.out.println("el texto contiene java");
                } else {
                    System.out.println("El texto no contiene java");
                }
                break;

            case 3:
                System.out.println(texto.trim());
                String resultado = texto.trim().length() > 10 ? "Texto largo " : " Texto corto ";
                System.out.println(resultado);
                break;

        }
        sc.close();
    }
}
