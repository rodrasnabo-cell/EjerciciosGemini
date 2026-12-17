import java.util.Scanner;

public class BuscadorSuerte {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 100; i++) {
            if (i % 7== 0 && i% 13==0){
                System.out.println(i);
                break;

            }

        }
        System.out.println(" El programa se ha detenido");

    }
}
