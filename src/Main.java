import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double valorOriginal = scanner.nextDouble();
        double desconto = scanner.nextDouble();

        if (desconto < 0 || desconto > 100) {
            System.out.println("Desconto invalido");
        } else {
            double valorFinal = valorOriginal - (valorOriginal * desconto / 100);
            System.out.printf("%.2f%n", valorFinal);
        }

        scanner.close();
    }
}
