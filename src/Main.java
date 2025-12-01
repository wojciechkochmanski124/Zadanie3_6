import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj liczbę (n >= 0): ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Silnia jest zdefiniowana tylko dla liczb >= 0.");
            return;
        }

        BigInteger silnia = BigInteger.ONE;

        for (int i = 1; i <= n; i++) {
            silnia = silnia.multiply(BigInteger.valueOf(i));
        }

        System.out.println(n + "! =");
        System.out.println(silnia);
    }
}
