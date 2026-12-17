package EjerciciosGemini;

import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la cantidad de numeros que vas a introducir");
        int N = sc.nextInt();
        int contador = 0;
        int contadorPares = 0;
        int contadorImpares = 0;
        if (N > 0) {
            for (int i = 0; i < N; i++) {
                System.out.println("Introduce el numero para la posicion: " + i);
                int num = sc.nextInt();
                contador = contador + num;
                if (num % 2 == 0) {
                    contadorPares = contadorPares + 1;
                } else {
                    contadorImpares = contadorImpares + 1;
                }

            }


        } else {
            System.out.println("Cantidad de numeros incorecta, tu cantidad ha de ser mayor a 0");
        }
        System.out.println(" La cantidad de pares es: " + contadorPares + " la cantidad de impares es: " + contadorImpares + " la suma total de los numeros es: " + contador);

    }
}
