package EjerciciosGemini;


import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 1;
        int numeroMayor = 0;
        int numPos = 0;
        while (num != 0) {
            System.out.println("Introduce un numero");
            num = sc.nextInt();
            if (num < 0) {
                continue;
            } else if (num > 0 && num <= 100) {
                numPos = numPos + 1;
                if (num > numeroMayor) {
                    numeroMayor = num;
                }

            } else if (num > 100) {
                System.out.println("Se ha introducido un numero mayor de 100, saliendo del programa");
                break;

            }



        }
        if (numeroMayor!=0){
            System.out.println("El numero mas alto ha sido: " + numeroMayor);
            System.out.println("La cantidad de numeros positivos es: " + numPos);
        }



    }
}
