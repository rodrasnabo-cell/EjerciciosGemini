package EjerciciosGemini;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double Nota = 0;
        do {
            System.out.println("Introduce tu nota ");
            Nota = sc.nextDouble();
            if (Nota < 0.0 || Nota > 10.0) {
                System.out.println("Nota introducida invalida");
            }

        } while (Nota < 0.0 || Nota > 10.0);
        if (Nota < 5.0 && Nota >= 0.0) {
            System.out.println("Estas suspenso");
        } else if (Nota >= 5 && Nota < 7.0) {
            System.out.println("Estas aprobado");

        } else if (Nota >= 7 && Nota < 9.0) {
            System.out.println("Notable");

        } else if (Nota >= 9 && Nota <= 10) {

            System.out.println("Sobresaliente");


        }
    }
}
