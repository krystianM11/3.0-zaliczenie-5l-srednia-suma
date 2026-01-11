import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int suma = 0;

        // Wczytanie 5 liczb
        for (int i = 1; i <= 5; i++) {
            System.out.print("Podaj liczbę " + i + ": ");
            int liczba = scanner.nextInt();
            suma += liczba;
        }

        // Obliczenie średniej
        double srednia = suma / 5.0;

        // Wyświetlenie wyników
        System.out.println("Suma liczb: " + suma);
        System.out.println("Średnia: " + srednia);

        scanner.close();
    }
}
