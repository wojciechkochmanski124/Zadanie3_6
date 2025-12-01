import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Podaj zakres tabliczki mnożenia (maksymalnie 28):");
        int n = sc.nextInt();

        // Nagłówek
        System.out.print("    ");
        for (int i = 1; i <= n; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();

        // Linia oddzielająca — długość zależna od zakresu
        System.out.print("    ");
        for (int i = 0; i < n * 4; i++) {
            System.out.print("-");
        }
        System.out.println();

        // Tabliczka mnożenia
        for (int i = 1; i <= n; i++) {
            System.out.printf("%2d |", i);
            for (int j = 1; j <= n; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}
