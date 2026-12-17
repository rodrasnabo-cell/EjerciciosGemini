import java.util.Scanner;

public class NumerosProibidos {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero postivo N");
        int Num = sc.nextInt();

        for (int i = 1; i < Num; i++) {
            if (i % 3 != 0 && i % 5 != 0) {
                System.out.println(i);
            } else {
                continue;
            }


        }
    }
}
