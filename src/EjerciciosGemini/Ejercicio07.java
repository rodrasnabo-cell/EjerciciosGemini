package EjerciciosGemini;

import java.util.Scanner;

public class Ejercicio07 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[5];

        double notaPos;
        for (int i = 0; i < notas.length; i++) {
            do {


                System.out.println("Introduce la nota para la posicion " + (i + 1));

                notaPos = sc.nextDouble();

                if (notaPos < 0 || notaPos > 10) {
                    System.out.println("Nota invalida debe ser entre 0 y 10");
                }
            } while (notaPos < 0 || notaPos > 10);
            notas[i] = notaPos;

        }
        // Inicializas tus variables ANTES del bucle
        double suma = 0;
        int aprobados = 0;
        int suspensos = 0;
        double max = notas[0]; // truco: empieza con la primera nota del array
        double min = notas[0];

        for (double nota : notas) {
            suma += nota; // acumulas para la media

            if (nota >= 5.0) {
                aprobados++;
            } else {
                suspensos++;
            }

            if (nota > max) {
                max = nota;
            }
            if (nota < min) {
                min = nota;
            }
        }

        double media = suma / notas.length;
        System.out.printf("Media: %.2f%n", media);
        System.out.println("Aprobados: " + aprobados + " | Suspensos: " + suspensos);
        System.out.println("Máxima: " + max + " | Mínima: " + min);

        for (int i = notas.length - 1; i >= 0; i--) {
            System.out.println(notas[i]);

        }

        sc.close();
    }
}
