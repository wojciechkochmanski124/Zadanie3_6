import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Podaj dowolny tekst:");
        String tekst = sc.nextLine();

        StringBuilder wynik = new StringBuilder();

        for (int i = 0; i < tekst.length(); i++) {
            char c = tekst.charAt(i);

            // Jeśli litera mała → zamień na dużą
            if (Character.isLowerCase(c)) {
                wynik.append(Character.toUpperCase(c));
            }
            // Jeśli litera duża → zamień na małą
            else if (Character.isUpperCase(c)) {
                wynik.append(Character.toLowerCase(c));
            }
            // Inne znaki pozostają bez zmian
            else {
                wynik.append(c);
            }
        }

        System.out.println("Po zamianie:");
        System.out.println(wynik);
    }
}
