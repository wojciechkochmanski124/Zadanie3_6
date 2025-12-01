import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj znak: ");
        char znak = sc.next().charAt(0);

        System.out.print("Podaj wysokość h (>0): ");
        int h = sc.nextInt();

        if (h <= 0) {
            System.out.println("Wysokość musi być większa od 0!");
            return;
        }

        System.out.println("\nPełna choinka:\n");

        // --- Pełna choinka ---
        for (int i = 1; i <= h; i++) {
            // spacje
            for (int s = 0; s < h - i; s++) {
                System.out.print(" ");
            }
            // znaki
            for (int z = 0; z < 2 * i - 1; z++) {
                System.out.print(znak);
            }
            System.out.println();
        }

        System.out.println("\nPusta choinka:\n");

        // --- Pusta choinka ---
        for (int i = 1; i <= h; i++) {

            // spacje przed
            for (int s = 0; s < h - i; s++) {
                System.out.print(" ");
            }

            if (i == 1) {
                // czubek choinki
                System.out.println(znak);
            } else if (i == h) {
                // podstawa: pełna linia
                for (int z = 0; z < 2 * i - 1; z++) {
                    System.out.print(znak);
                }
                System.out.println();
            } else {
                // boki choinki
                System.out.print(znak); // lewy bok

                for (int w = 0; w < 2 * i - 3; w++) {
                    System.out.print(" "); // wnętrze
                }

                System.out.println(znak); // prawy bok
            }
        }
    }
}

